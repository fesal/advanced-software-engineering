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
        // ketu zgjidhen klasat konkrete, jo te sherbimi
        Card card = new Card();
        MemoryStore store = new MemoryStore();
        Sms sms = new Sms();
        ReservationService service = new ReservationService(card, store, sms);

        Course course = service.course;
        List<Reservation> rows = store.rows;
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
        check(adminScreen(service) == 1, "Raporti");

        checkDeclined();
        checkEmail();
    }

    // e njejta shume prej 90 €, por kesaj here pagesa refuzohet
    static void checkDeclined() {
        List<Integer> attempts = new ArrayList<>();
        PaymentPort declining = cents -> {
            attempts.add(cents);
            return false;
        };
        MemoryStore store = new MemoryStore();
        Sms sms = new Sms();
        ReservationService service = new ReservationService(declining, store, sms);

        String result = studentScreen(service);
        System.out.println("Pagesa e refuzuar   " + result + "   vende të lira " + service.course.seats);
        check(result.equals("DECLINED") && attempts.equals(List.of(9000)), "Refuzimi");
        check(service.course.seats == 1 && store.count() == 0 && sms.messages.isEmpty(),
            "Pas refuzimit nuk ndryshon asgjë");
    }

    // njoftimi me email, ReservationService mbetet i njejti
    static void checkEmail() {
        EmailNotifier email = new EmailNotifier();
        ReservationService service = new ReservationService(new Card(), new MemoryStore(), email);

        String result = studentScreen(service);
        System.out.println("Me email   " + result + "   " + email.emails.get(0));
        check(result.equals("CONFIRMED")
            && email.emails.equals(List.of("Email: Student1, Java Advanced")), "Email");
    }
}
