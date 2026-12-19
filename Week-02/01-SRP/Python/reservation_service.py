from reservation import Reservation
from seat_inventory import SeatInventory
from pricing_policy import PricingPolicy
from payment_gateway import InMemoryPaymentGateway
from reservation_store import InMemoryReservationStore
from notifier import ConfirmationNotifier


class ReservationService:
    # kjo klase vetem e cakton rendin e hapave, punen e bejne klasat tjera

    def __init__(self, course, seats=None, pricing=None, payment=None, store=None, notifier=None):
        self.course = course
        self.seats = seats or SeatInventory()
        self.pricing = pricing or PricingPolicy()
        self.payment = payment or InMemoryPaymentGateway()
        self.store = store or InMemoryReservationStore()
        self.notifier = notifier or ConfirmationNotifier()

    def reserve(self, student):
        if not self.seats.available(self.course):
            return "FULL"
        total = self.pricing.price(student.plan, self.course.fee)
        if not self.payment.charge(total):
            return "DECLINED"

        r = Reservation(student.name, self.course.title, total)
        self.seats.take(self.course)
        self.store.save(r)        # se pari ruhet, pastaj njoftohet
        self.notifier.send(r)
        return "CONFIRMED"

    # i lame keto qe main.py dhe testi i vjeter te punojne si me pare
    @property
    def charges(self):
        return self.payment.charges

    @property
    def rows(self):
        return self.store.rows

    @property
    def messages(self):
        return self.notifier.messages
