from pricing_service import PricingService
from reservation import Reservation
from seatChecker import SeatChecker
from PaymentManager import PaymentManager
from NotificationService import NotificationService



class ReservationService:
    def __init__(self, course):
        self.course = course
        self.pricing = PricingService()
        self.charges = []
        self.rows = []
        self.messages = []
        self.seatChecker = SeatChecker
        self.PaymentManager = PaymentManager
        self.NotificationService = NotificationService

    
def reserve(self, student):
    if not self.seatChecker.has_available_seats(self.course):
        return "FULL"

    total = self.pricing.price(student.plan, self.course.fee)

    self.paymentManager.add_payment(total)

    self.seatManager.reserve_seat(self.course)

    self.rows.append(
        Reservation(student.name, self.course.title, total)
    )

    self.notificationService.create_message(
        student, self.course, total
    )

    return "CONFIRMED"

