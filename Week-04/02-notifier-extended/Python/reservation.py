from dataclasses import dataclass


def blank(value):
    return value is None or not value.strip()


@dataclass(frozen=True)
class Reservation:
    student: str
    course: str
    email: str | None
    phone: str | None
    mail: bool
    sms: bool
    priority: bool


class Builder:
    def __init__(self, student, course):
        self.student = student
        self.course = course
        self._email = self._phone = None
        self.mail = self.sms = self._priority = False

    def email(self, value):
        self._email = value
        return self

    def phone(self, value):
        self._phone = value
        return self

    def email_enabled(self, value):
        self.mail = value
        return self

    def sms_enabled(self, value):
        self.sms = value
        return self

    def priority(self, value):
        self._priority = value
        return self

    def build(self):
        if blank(self.student) or blank(self.course):
            raise ValueError("duhet studenti dhe kursi")
        if not self.mail and not self.sms:
            raise ValueError("Te pakten nje kanal duhet mu perdor")
        if self.mail and blank(self._email):
            raise ValueError("email eshte enabled por adresa po mungon")
        if self.sms and blank(self._phone):
            raise ValueError("Sms eshte enabled por telefoni mungon")

        return Reservation(self.student.strip(), self.course.strip(),
                           self._email, self._phone, self.mail,
                           self.sms, self._priority)
