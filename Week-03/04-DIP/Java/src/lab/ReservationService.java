package lab;

class ReservationService implements Booking, Administration {
    final Course course = new Course();
    private final Seats seats = new Seats();
    private final Pricing pricing;
    private final PaymentPort payment;
    private final ReservationStore store;
    private final Notifier notifier;

    ReservationService(Pricing pricing, PaymentPort payment, ReservationStore store, Notifier notifier) {
        this.pricing = pricing;
        this.payment = payment;
        this.store = store;
        this.notifier = notifier;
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

    public void addSeats(int number) {
        if (number <= 0) throw new IllegalArgumentException("Kapacitet i pavlefshëm");
        course.seats += number;
    }

    public int count() { return store.count(); }

}
