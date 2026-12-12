import unittest
from course import Course
from student import Student
from reservation_service import ReservationService


class ReservationTest(unittest.TestCase):
    def test_last_seat(self):
        course = Course("Java Advanced", 10000, 1)
        service = ReservationService(course)
        self.assertEqual(service.reserve(Student("Ana", "STUDENT")), "CONFIRMED")
        self.assertEqual(course.seats, 0)
        self.assertEqual(service.reserve(Student("Ben", "STANDARD")), "FULL")
        self.assertEqual(course.seats, 0)
        self.assertEqual(len(service.rows), 1)
        r = service.rows[0]
        self.assertEqual((r.student, r.course, r.cents), ("Ana", course.title, 9000))
        self.assertEqual(service.charges, [9000])
        self.assertEqual(service.messages, ["Ana, Java Advanced u konfirmua për 90,00 €"])
    def test_staff_reservation(self):
        course = Course("Java Advanced", 10000, 1)
        service = ReservationService(course)
        self.assertEqual(service.reserve(Student("Dea", "STAFF")), "CONFIRMED")
        self.assertEqual(course.seats, 0)
        r = service.rows[0]
        self.assertEqual((r.student, r.course, r.cents), ("Dea", course.title, 7500))
        self.assertEqual(service.charges, [7500])
        self.assertEqual(service.messages, ["Dea, Java Advanced u konfirmua për 75,00 €"])

    def test_staff_reservation(self):
        course = Course("Java Advanced", 10000, 1)
        service = ReservationService(course)
        self.assertEqual(service.reserve(Student("Dea", "STAFF")), "CONFIRMED")
        self.assertEqual(course.seats, 0)
        r = service.rows[0]
        self.assertEqual((r.student, r.course, r.cents), ("Dea", course.title, 7500))
        self.assertEqual(service.charges, [7500])
        self.assertEqual(service.messages, ["Dea, Java Advanced u konfirmua për 75,00 €"])