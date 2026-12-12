from pricing_policy import PricingPolicy
from payment_ledger import PaymentLedger
from reservation_repository import ReservationRepository
from confirmation_notifier import ConfirmationNotifier


class ReservationService:
    def __init__(self, course):
        self.course = course
        self.pricing = PricingPolicy()
        self.payments = PaymentLedger()
        self.repository = ReservationRepository()
        self.notifier = ConfirmationNotifier()

    @property
    def charges(self):
        return self.payments.charges

    @property
    def rows(self):
        return self.repository.rows

    @property
    def messages(self):
        return self.notifier.messages

    def reserve(self, student):
        if self.course.seats <= 0:
            return "FULL"
        total = self.pricing.price(self.course, student)
        self.payments.charge(total)
        self.course.seats -= 1
        self.repository.save(student, self.course, total)
        self.notifier.confirm(student, self.course, total)
        return "CONFIRMED"