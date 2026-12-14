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

        testFullCourse();
        testStandardFirst();
        System.out.println("OK");
    }

    private static void testFullCourse() {
        Course course = new Course("Java Advanced", 10000, 0);
        ReservationService service = new ReservationService(course);
        Student ana = new Student("Ana", "STUDENT");
        String result = service.reserve(ana);
        check(result.equals("FULL"), "Full course");
        check(course.seats == 0, "No seats");
        check(service.rows.isEmpty(), "No reservations");
        check(service.charges.isEmpty(), "No payments");
        check(service.messages.isEmpty(), "No SMS");
    }

    private static void testStandardFirst() {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        Student ben = new Student("Ben", "STANDARD");
        String result = service.reserve(ben);
        check(result.equals("CONFIRMED"), "STANDARD");
        check(course.seats == 0, "Last seat");
        check(service.rows.size() == 1, "One reservation");
        Reservation reservation = service.rows.get(0);
        check(reservation.cents == 10000, "Full price");
        check(service.charges.equals(List.of(10000)), "STANDARD payment");
        check(service.messages.equals(List.of("Ben, Java Advanced u konfirmua për 100,00 €")), "STANDARD SMS");
    }
}
