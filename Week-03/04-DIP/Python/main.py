from booking import Booking
from administration import Administration
from card import Card
from payment_port import PaymentPort
from student import Student
from reservation_service import ReservationService


def check(ok, message):
    if not ok:
        raise AssertionError(message)


def student_screen(access: Booking):
    return access.reserve(Student("Student1", "STUDENT"))


def admin_screen(access: Administration):
    return access.count()


class DecliningPayment(PaymentPort):
    def __init__(self):
        self.attempts = []

    def charge(self, cents: int) -> bool:
        self.attempts.append(cents)
        return False


def main():
    card = Card()
    service = ReservationService(card)
    course = service.course
    store = service.store
    sms = service.notifier
    first = student_screen(service)
    second = service.reserve(Student("Student2", "STANDARD"))
    print("Student1", first, "Student2", second, card.charges)
    check(first == "CONFIRMED" and second == "FULL", "Kapaciteti")
    check(card.charges == [9000] and course.seats == 0, "Pagesa")
    check(len(store.rows) == 1 and store.rows[0].student == "Student1", "Ruajtja")
    check(sms.messages == ["Student1, Java Advanced u konfirmua për 90,00 €"], "SMS")

    declining_payment = DecliningPayment()
    declined_service = ReservationService(declining_payment)
    result = student_screen(declined_service)
    reservations = admin_screen(declined_service)
    print("Student1", result, "pagesa", declining_payment.attempts,
          "vende", declined_service.course.seats, "rezervime", reservations,
          "SMS", len(declined_service.notifier.messages))
    check(result == "DECLINED" and declining_payment.attempts == [9000], "Refuzimi i pagesës")
    check(declined_service.course.seats == 1 and reservations == 0
          and not declined_service.notifier.messages, "Gjendja pas refuzimit")

if __name__ == "__main__":
    main()
