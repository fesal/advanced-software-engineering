import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    private final PricingService pricing = new PricingService();
    private final MemoryStore store = new MemoryStore();
    private final SMSNotifier notifier = new SMSNotifier();
    public final List<Reservation> rows = store.rows;
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = notifier.messages;

    public ReservationService(Course course) {
        this.course = course;
    }

    public String reserve(Student s) {
        if (course.seats <= 0) return "FULL";
        int total = pricing.price(s, course.fee);
        charges.add(total);
        course.seats--;
        store.save(new Reservation(s.name, course.title, total));
        notifier.confirm(s, course, total);
        return "CONFIRMED";
    }
}
