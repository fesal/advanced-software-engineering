package lab;

class ReservationService implements Booking, Administration {
    private final Course course;
    private final Seats seats = new Seats();
    private final Pricing pricing;
    private final ReservationStore store;
    private final Notifier notifier;
    private final PaymentPort payment;

    ReservationService(Course course, Pricing pricing,
                       ReservationStore store, Notifier notifier,
                       PaymentPort payment) {
        this.course = course;
        this.pricing = pricing;
        this.store = store;
        this.notifier = notifier;
        this.payment = payment;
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
