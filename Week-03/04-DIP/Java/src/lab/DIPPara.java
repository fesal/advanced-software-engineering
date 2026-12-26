package lab;

import java.util.*;

// Shembull i pavarur. Të dhënat jetojnë vetëm gjatë ekzekutimit.
public class DIPPara {

    static final Student Student1 = new Student("Student1", "STUDENT");

    static String euros(int cents) {
        return String.format(Locale.ROOT, "%d,%02d €", cents / 100, cents % 100);
    }

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    static Pricing configure() {
        Pricing p = new Pricing();
        p.register("STUDENT", c -> (int)(c * 90L / 100));
        p.register("PROFESSOR", c -> (int)(c * 80L / 100));
        p.register("ALUMNI", c -> (int)(c * 85L / 100));
        return p;
    }

    static String studentScreen(Booking access) {
        return access.reserve(Student1);
    }

    static int adminScreen(Administration access) {
        return access.count();
    }

    public static void main(String[] args) {
        Course course = new Course();
        MemoryStore db = new MemoryStore();
        Sms sms = new Sms();
        Card card = new Card();
        ReservationService service = new ReservationService(
            course, configure(), db, sms, card);
        List<Reservation> rows = db.rows;
        List<String> messages = sms.messages;
        List<Integer> charges = card.charges;

        System.out.println("Java Advanced   100,00 €   1 vend i lirë");
        String first = studentScreen(service);
        check(first.equals("CONFIRMED"), "Rezervimi i Student1");
        System.out.println(first + "   " + messages.get(0));
        String second = service.reserve(new Student("Student2", "STANDARD"));
        System.out.println("Student2   " + second + "   vende të lira " + course.seats);
        check(second.equals("FULL") && course.seats == 0, "Kapaciteti");
        check(charges.equals(List.of(9000)), "Duhet vetëm një pagesë prej 90 €");
        check(rows.equals(List.of(new Reservation("Student1", "Java Advanced", 9000))), "Ruajtja");
        check(messages.equals(List.of("Student1, Java Advanced u konfirmua për 90,00 €")), "SMS");
        check(adminScreen(service) == 1, "Raporti i administratorit");

        // Refuzim i kontrolluar: ofruesi regjistron shumën dhe e refuzon pagesën e vlefshme.
        Course fresh = new Course();
        MemoryStore testDb = new MemoryStore();
        Email email = new Email();
        List<Integer> calls = new ArrayList<>();
        PaymentPort reject = cents -> {
            calls.add(cents);
            return false;
        };
        ReservationService test = new ReservationService(
            fresh, configure(), testDb, email, reject);
        String status = test.reserve(Student1);
        System.out.println("Student1 me ofrues që refuzon   " + status + "   vende të lira " + fresh.seats);
        check(status.equals("DECLINED"), "Statusi pas refuzimit");
        check(calls.equals(List.of(9000)), "Ofruesi thirret një herë me 9000");
        check(fresh.seats == 1 && testDb.count() == 0 && email.messages.isEmpty(),
            "Pas refuzimit: vendi i lirë, pa rezervim, pa njoftim");

        // Riprovim me kartë që pranon dhe me njoftues email, mbi të njëjtin kurs dhe regjistër.
        ReservationService retry = new ReservationService(
            fresh, configure(), testDb, email, new Card());
        check(retry.reserve(Student1).equals("CONFIRMED"), "Konfirmimi");
        System.out.println("Student1 me kartë, email   CONFIRMED   " + email.messages.get(0));
        check(fresh.seats == 0 && testDb.count() == 1, "Vendi i fundit dhe një rezervim");
        check(email.messages.size() == 1
            && email.messages.get(0).contains("Student1")
            && email.messages.get(0).contains("Java Advanced"), "Emaili");
    }
}
