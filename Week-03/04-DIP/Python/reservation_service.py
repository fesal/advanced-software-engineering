from booking import Booking
from administration import Administration
from payment_port import PaymentPort
from store import Store
from notifier import Notifier
from reservation import Reservation


class ReservationService(Booking, Administration):
    def __init__(self, payment: PaymentPort, store: Store, notifier: Notifier,
                 pricing, seats, course):
        self.payment = payment
        self.store = store
        self.notifier = notifier
        self.pricing = pricing
        self.seats = seats
        self.course = course
        
    def reserve(self, student):
        if not self.seats.available(self.course):
            return "FULL"
        total = self.pricing.price(student.plan, self.course.fee)
        if not self.payment.charge(total):
            return "DECLINED"
        row = Reservation(student.name, self.course.title, total)
        self.seats.take(self.course)
        self.store.save(row)
        self.notifier.send(row)
        return "CONFIRMED"

    def count(self):
        return self.store.count()

    def add_seats(self, number):
        if number <= 0:
            raise ValueError("Kapacitet i pavlefshëm")
        self.course.seats += number
