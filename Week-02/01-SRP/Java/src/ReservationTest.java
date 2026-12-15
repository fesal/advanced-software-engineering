import java.util.List;

public class ReservationTest {
    static void check(boolean ok, String field) {
        if (!ok) throw new AssertionError(field);
    }

    public static void main(String[] args) {
        testStudentThenFull();
        testCourseEmptyAtStart();
        testStandardStudentFirst();
        System.out.println("OK");
    }

    private static void testStudentThenFull() {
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
    }

    private static void testCourseEmptyAtStart() {
        Course course = new Course("Java Advanced", 10000, 0);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Ana", "STUDENT")).equals("FULL"), "Kurs pa vende");
        check(course.seats == 0, "Vende te mbetura 0");
        check(service.rows.isEmpty(), "Asnje rezervim");
        check(service.charges.isEmpty(), "Asnje pagese");
        check(service.messages.isEmpty(), "Asnje mesazh");
    }

    private static void testStandardStudentFirst() {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Ben", "STANDARD")).equals("CONFIRMED"), "Standard i pari");
        check(course.seats == 0 && service.rows.size() == 1, "Rezervimi standard");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Ben") && r.course.equals(course.title) && r.cents == 10000, "Cmimi 10000");
        check(service.charges.equals(List.of(10000)), "Pagesa 10000");
        check(service.messages.equals(List.of("Ben, Java Advanced u konfirmua për 100,00 €")), "SMS standard");
    }
}
