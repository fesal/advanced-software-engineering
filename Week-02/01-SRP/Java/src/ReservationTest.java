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
        check(emptyService.reserve(new Student("Ben", "STANDARD")).equals("FULL"), "Pa vende");
        check(empty.seats == 0 && emptyService.rows.isEmpty() && emptyService.charges.isEmpty(), "Pa pagese");

        Course first = new Course("Java Advanced", 10000, 1);
        ReservationService firstService = new ReservationService(first);
        check(firstService.reserve(new Student("Ben", "STANDARD")).equals("CONFIRMED"), "Standard i pari");
        check(firstService.charges.equals(List.of(10000)), "10000 cente");
        check(first.seats == 0 && firstService.rows.size() == 1, "Standard ruajtja");

        System.out.println("OK");
    }
}
