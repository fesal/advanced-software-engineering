import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = new ArrayList<>();

    public ReservationService(Course course) {
        this.course = course;
    }

    public String reserve(Student student) {
        if (course.seats <= 0) {
            return "FULL";
        }

        int total = PricingService.price(student.plan, course.fee);
        charges.add(total);
        course.seats--;

        Reservation reservation = new Reservation(student.name, course.title, total);
        rows.add(reservation);
        String message = ConfirmationMessage.format(reservation);
        messages.add(message);
        return "CONFIRMED";
    }
}
