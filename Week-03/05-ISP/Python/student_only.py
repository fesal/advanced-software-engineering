from booking import Booking


# objekt testi per ekranin e studentit, i duhet vetem reserve()
class StudentOnly(Booking):
    def reserve(self, student):
        return "TEST"
