from booking import Booking


class StudentOnly(Booking):
    def reserve(self, student):
        return "TEST"
