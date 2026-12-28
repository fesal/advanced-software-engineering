public class FacadeBoundaryTest {
    public static void main(String[] args) {
        CourseService course = new CourseService("Java Advanced", 1);
        PaymentService payment = new PaymentService(true);
        BookingFacade facade = new BookingFacade(
            course, payment, new ReservationRepository(), new EmailNotifier(0));
        Reservation unknownCourse = new Reservation.Builder("Student1", "Unknown course")
            .email("student@example.org").emailEnabled(true).build();

        try {
            facade.reserve(unknownCourse);
            throw new AssertionError("Unknown course should be rejected");
        } catch (IllegalArgumentException expected) {
            if (payment.calls != 0 || course.seats != 1 || facade.size() != 0) {
                throw new AssertionError("Rejected course must not change reservation state");
            }
        }

        System.out.println("Unknown course rejected before payment: OK");
    }
}
