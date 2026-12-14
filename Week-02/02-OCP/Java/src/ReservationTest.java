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
        ReservationService staff = new ReservationService(staffCourse);
        Student mira = new Student("Mira", "STAFF");
        String result = staff.reserve(mira);
        check(result.equals("CONFIRMED"), "STAFF");
        check(staffCourse.seats == 0, "STAFF seats");
        check(staff.rows.size() == 1, "One reservation");
        Reservation reservation = staff.rows.get(0);
        check(reservation.cents == 7500, "STAFF price");
        check(staff.charges.equals(List.of(7500)), "STAFF payment");
        check(staff.messages.equals(List.of("Mira, Java Advanced u konfirmua për 75,00 €")), "STAFF SMS");
        System.out.println("OK");
    }
}
