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

        Course staffCourse = new Course("Java Advanced", 10000, 1);
        ReservationService staffService = new ReservationService(staffCourse);
        check(staffService.reserve(new Student("Sara", "STAFF")).equals("CONFIRMED"), "Sara");
        check(staffService.rows.get(0).cents == 7500, "STAFF çmimi i ruajtur");
        check(staffService.charges.equals(List.of(7500)), "STAFF pagesa");
        check(staffService.messages.equals(List.of("Sara, Java Advanced u konfirmua për 75,00 €")), "STAFF mesazhi");
        System.out.println("OK");
    }
}
