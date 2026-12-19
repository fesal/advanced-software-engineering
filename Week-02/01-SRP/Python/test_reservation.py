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

    def test_course_without_seats_from_start(self):
        course = Course("Java Advanced", 10000, 0)
        service = ReservationService(course)
        self.assertEqual(service.reserve(Student("Ana", "STUDENT")), "FULL")
        self.assertEqual(course.seats, 0)
        self.assertEqual(service.charges, [])
        self.assertEqual(service.rows, [])
        self.assertEqual(service.messages, [])

    def test_standard_student_reserves_first(self):
        course = Course("Java Advanced", 10000, 1)
        service = ReservationService(course)
        self.assertEqual(service.reserve(Student("Ben", "STANDARD")), "CONFIRMED")
        self.assertEqual(course.seats, 0)
        self.assertEqual(service.charges, [10000])
        r = service.rows[0]
        self.assertEqual((r.student, r.course, r.cents), ("Ben", course.title, 10000))
        self.assertEqual(service.messages, ["Ben, Java Advanced u konfirmua për 100,00 €"])

    def test_declined_payment_changes_nothing(self):
        class DecliningPayment:
            charges = []

            def charge(self, cents):
                return False

        course = Course("Java Advanced", 10000, 1)
        service = ReservationService(course, payment=DecliningPayment())
        self.assertEqual(service.reserve(Student("Ana", "STUDENT")), "DECLINED")
        self.assertEqual(course.seats, 1)
        self.assertEqual(service.rows, [])
        self.assertEqual(service.messages, [])
