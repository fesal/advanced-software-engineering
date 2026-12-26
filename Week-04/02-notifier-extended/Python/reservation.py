from dataclasses import dataclass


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
        student = (self.student or "").strip()
        course = (self.course or "").strip()
        if not student or not course:
            raise ValueError("Studenti dhe kursi janë të detyrueshëm")
        if not (self.mail or self.sms):
            raise ValueError("Duhet të aktivizohet së paku një kanal")
        if self.mail and not (self._email or "").strip():
            raise ValueError("Kanali i emailit kërkon adresë")
        if self.sms and not (self._phone or "").strip():
            raise ValueError("Kanali SMS kërkon numër telefoni")

        return Reservation(student, course,
                           self._email, self._phone, self.mail,
                           self.sms, self._priority)
