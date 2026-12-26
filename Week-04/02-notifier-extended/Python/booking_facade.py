from course_service import CourseService
from payment_service import PaymentService
from reservation_repository import ReservationRepository
from reservation import Builder
from temporary_failure import TemporaryFailure


class BookingFacade:
    def __init__(self, notifier, course=None, payment=None, repo=None, channels=None):
        self.notifier = notifier
        self.course = course or CourseService("Java Advanced", 1)
        self.payment = payment or PaymentService(True)
        self.repo = repo or ReservationRepository()
        self.channels = channels

    def size(self):
        return self.repo.size()

    def reserve(self, r):
        if isinstance(r, str):
            r = Builder(r, self.course.title).email(r).email_enabled(True).build()
        if r.course != self.course.title:
            raise ValueError("Kursi nuk ekziston")
        if self.repo.contains(r):
            return "ALREADY_BOOKED"
        if not self.course.available():
            return "FULL"
        if not self.payment.pay():
            return "PAYMENT_DECLINED"
        self.repo.save(r)
        self.course.take()
        return self.notify_student(r)

    def notify_student(self, r):
        if self.channels is not None:
            return self.channels.send(r)
        try:
            if not r.mail:
                return "SAVED_UNSENT"
            self.notifier.send(r.email, r.course)
            return "PARTIAL" if r.sms else "CONFIRMED"
        except TemporaryFailure:
            return "SAVED_UNSENT"
