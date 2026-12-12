from reservation import Reservation


class ReservationRepository:
    def __init__(self):
        self.rows = []

    def save(self, student, course, cents):
        self.rows.append(Reservation(student.name, course.title, cents))