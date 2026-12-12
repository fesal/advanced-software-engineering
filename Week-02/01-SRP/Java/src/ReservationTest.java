import java.util.List;

public class ReservationTest {
    static void check(boolean ok, String field) {
        if (!ok) throw new AssertionError(field);
    }

    public static void main(String[] args) {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Ana", "STUDENT")).equals("CONFIRMED"), "Ana");
        check(course.seats == 0, "Kapaciteti");
        check(service.reserve(new Student("Ben", "STANDARD")).equals("FULL"), "Ben");
        check(course.seats == 0 && service.rows.size() == 1, "Rezervimet");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Ana") && r.course.equals(course.title) && r.cents == 9000, "Rezervimi");
        check(service.charges.equals(List.of(9000)), "Pagesat");
        check(service.messages.equals(List.of("Ana, Java Advanced u konfirmua për 90,00 €")), "SMS");

        Course empty = new Course("Java Advanced", 10000, 0);
        ReservationService emptyService = new ReservationService(empty);
        check(emptyService.reserve(new Student("Dea", "STUDENT")).equals("FULL"), "Kurs pa vende");
        check(emptyService.rows.isEmpty() && emptyService.charges.isEmpty() && emptyService.messages.isEmpty(), "Pa efekte");

        Course fresh = new Course("Java Advanced", 10000, 1);
        ReservationService freshService = new ReservationService(fresh);
        check(freshService.reserve(new Student("Eri", "STANDARD")).equals("CONFIRMED"), "Eri");
        check(freshService.charges.equals(List.of(10000)) && freshService.rows.get(0).cents == 10000, "STANDARD 10000");
        System.out.println("OK");
    }
}
