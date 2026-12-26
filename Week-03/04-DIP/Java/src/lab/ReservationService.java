package lab;

import java.util.Objects;

class ReservationService implements Booking, Administration {
    final Course course;
    final Seats seats = new Seats();
    final Pricing pricing;
    final ReservationStore store;
    final Notifier notifier;
    final PaymentPort payment;

    ReservationService(
        Course course,
        Pricing pricing,
        ReservationStore store,
        Notifier notifier,
        PaymentPort payment
    ) {
        this.course = Objects.requireNonNull(course, "course");
        this.pricing = Objects.requireNonNull(pricing, "pricing");
        this.store = Objects.requireNonNull(store, "store");
        this.notifier = Objects.requireNonNull(notifier, "notifier");
        this.payment = Objects.requireNonNull(payment, "payment");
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
