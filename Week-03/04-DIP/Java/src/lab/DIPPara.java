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
        Pricing pricing = configure();
        MemoryStore db = new MemoryStore();
        Sms sms = new Sms();
        Card card = new Card();
        ReservationService service = new ReservationService(course, pricing, db, sms, card);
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

        Course fresh = new Course();
        Pricing freshPricing = configure();
        MemoryStore testDb = new MemoryStore();
        EmailNotifier email = new EmailNotifier();
        List<Integer> declinedAttempts = new ArrayList<>();
        PaymentPort refusingPayment = cents -> {
            declinedAttempts.add(cents);
            return false;
        };
        ReservationService declined = new ReservationService(
            fresh, freshPricing, testDb, email, refusingPayment);
        String declinedResult = declined.reserve(Student1);
        check(declinedAttempts.equals(List.of(9000)), "Refuzimi i një pagese të vlefshme");
        check(declinedResult.equals("DECLINED"), "Statusi i pagesës së refuzuar");
        check(fresh.seats == 1, "Vendi ruhet pas refuzimit");
        check(testDb.count() == 0, "Nuk ruhet rezervim pas refuzimit");
        check(email.messages.isEmpty(), "Nuk dërgohet njoftim pas refuzimit");
        System.out.println("Pagesë e vlefshme 9000 centë e refuzuar: DECLINED, vendi ruhet.");

        ReservationService retry = new ReservationService(
            fresh, freshPricing, testDb, email, new Card());
        check(retry.reserve(Student1).equals("CONFIRMED"), "Konfirmimi pas riprovimit");
        check(fresh.seats == 0, "Vendi zihet pas riprovimit");
        check(testDb.count() == 1, "Ruhet vetëm një rezervim pas riprovimit");
        check(email.messages.size() == 1
            && email.messages.get(0).contains("Student1")
            && email.messages.get(0).contains("Java Advanced"), "Email-i i konfirmimit");
        System.out.println("Riprovimi me kartë: CONFIRMED, një rezervim dhe një email.");
    }
}
