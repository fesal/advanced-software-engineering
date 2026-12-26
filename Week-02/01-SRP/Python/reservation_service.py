
from reservation import Reservation


class Seats:
    def available(self, course):
        return course.seats > 0

    def take(self, course):
        course.seats -= 1

class Pricing:
    def price(self, plan, fee):
        if plan == "STUDENT":
            return fee * 90 // 100

        return fee

class Payment:
    def __init__(self):
        self.charges = []
        self.accepted = True

    def charge(self, total):
        if not self.accepted:
            return False

        self.charges.append(total)
        return True

class Store:
    def __init__(self):
        self.rows = []

    def save(self, reservation):
        self.rows.append(reservation)

class SmsNotifier:
    def __init__(self):
        self.messages = []

    def send(self, reservation):
        total = reservation.cents
        price = f"{total // 100},{total % 100:02d} €"

        message = (
            f"{reservation.student}, "
            f"{reservation.course} "
            f"u konfirmua për {price}"
        )

        self.messages.append(message)

class ReservationService:
    def __init__(self, course):
        self.course = course

        self.seats = Seats()
        self.pricing = Pricing()
        self.payment = Payment()
        self.store = Store()
        self.notifier = SmsNotifier()

        self.charges = self.payment.charges
        self.rows = self.store.rows
        self.messages = self.notifier.messages

    def reserve(self, student):
        if not self.seats.available(self.course):
            return "FULL"

        total = self.pricing.price(
            student.plan, self.course.fee
        )

        if not self.payment.charge(total):
            return "DECLINED"

        reservation = Reservation(
            student.name,
            self.course.title,
            total
        )

        self.seats.take(self.course)
        self.store.save(reservation)
        self.notifier.send(reservation)

        return "CONFIRMED"
