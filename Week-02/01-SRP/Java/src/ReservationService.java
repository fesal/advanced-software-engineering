import java.util.List;

public class ReservationService {
    private final Course course;
    private final SeatInventory seats = new SeatInventory();
    private final PricingService pricing = new PricingService();
    private final PaymentGateway payment = new PaymentGateway();
    private final MemoryStore store = new MemoryStore();
    private final Notifier notifier = new Notifier();

    public final List<Reservation> rows = store.rows;
    public final List<Integer> charges = payment.charges;
    public final List<String> messages = notifier.messages;

    public ReservationService(Course course) {
        this.course = course;
    }

    public String reserve(Student s) {
        if (!seats.available(course)) return "FULL";
        int total = pricing.price(s.plan(), course.fee);
        if (!payment.charge(total)) return "DECLINED";

        Reservation r = new Reservation(s.name(), course.title, total);
        seats.take(course);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }
}
