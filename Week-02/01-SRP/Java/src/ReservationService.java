import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    private final PricingPolicy pricing;
    private final PaymentGateway payments;
    private final ReservationRepository repository;
    private final ConfirmationNotifier notifier;

    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = new ArrayList<>();

    public ReservationService(Course course) {
        this.course = course;
        this.pricing = new PricingPolicy();
        this.payments = new PaymentGateway(charges);
        this.repository = new ReservationRepository(rows);
        this.notifier = new ConfirmationNotifier(messages);
    }

    public String reserve(Student s) {
        if (course.seats <= 0) return "FULL";
        int total = pricing.priceFor(s, course.fee);
        payments.charge(total);
        course.seats--;
        repository.save(new Reservation(s.name, course.title, total));
        notifier.sendConfirmation(s, course, total);
        return "CONFIRMED";
    }
}
