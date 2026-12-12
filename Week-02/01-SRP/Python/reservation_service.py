from reservation import Reservation
from price_calculator import PriceCalculator
from confirmation_formatter import ConfirmationFormatter


class ReservationService:
    

    def __init__(self, course):
        self.course = course
        self.charges = []
        self.rows = []
        self.messages = []
        self.pricing = PriceCalculator()
        self.confirmation = ConfirmationFormatter()

    def reserve(self, student):
        if self.course.seats <= 0:
            return "FULL"
        total = self.pricing.price_for(student, self.course)
        self.charges.append(total)
        self.course.seats -= 1
        self.rows.append(Reservation(student.name, self.course.title, total))
        self.messages.append(self.confirmation.format(student, self.course, total))
        return "CONFIRMED"
