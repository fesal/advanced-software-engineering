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
        if self.student is None or not self.student.strip():
            raise ValueError("Emri i studentit mungon")
        if self.course is None or not self.course.strip():
            raise ValueError("Kursi mungon")
        if not self.mail and not self.sms:
            raise ValueError("Duhet të paktën një kanal aktiv")
        if self.mail and (self._email is None or not self._email.strip()):
            raise ValueError("Emaili kërkon adresë")
        if self.sms and (self._phone is None or not self._phone.strip()):
            raise ValueError("SMS kërkon telefon")
        return Reservation(self.student.strip(), self.course.strip(),
                           self._email, self._phone, self.mail,
                           self.sms, self._priority)
