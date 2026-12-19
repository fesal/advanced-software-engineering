from card import Card
from memory_store import MemoryStore
from sms import Sms
from pricing import Pricing
from seats import Seats
from course import Course
from payment_port import PaymentPort
from booking import Booking
from administration import Administration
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
    def charge(self, cents: int) -> bool:
        return False


def main():
    card, course, store, sms = Card(), Course(), MemoryStore(), Sms()
    service = ReservationService(card, store, sms, Pricing(), Seats(), course)
    first = student_screen(service)
    second = service.reserve(Student("Student2", "STANDARD"))
    print("Student1", first, "Student2", second, card.charges)
    check(first == "CONFIRMED" and second == "FULL", "Kapaciteti")
    check(card.charges == [9000] and course.seats == 0, "Pagesa")
    check(len(store.rows) == 1 and store.rows[0].student == "Student1", "Ruajtja")
    check(sms.messages == ["Student1, Java Advanced u konfirmua për 90,00 €"], "SMS")

    declined_course, declined_store, declined_sms = Course(), MemoryStore(), Sms()
    declined_service = ReservationService(DecliningPayment(), declined_store, declined_sms,
                                          Pricing(), Seats(), declined_course)
    result = declined_service.reserve(Student("Student3", "STUDENT"))
    print("Pagesë e refuzuar", result)
    check(result == "DECLINED", "Refuzimi")
    check(declined_course.seats == 1, "Vendi nuk duhet të zihet")
    check(declined_store.count() == 0, "Asgjë nuk duhet të ruhet")
    check(declined_sms.messages == [], "Asnjë SMS")


if __name__ == "__main__":
    main()
