from reservation import Reservation

class Pricing:
    def price(self, plan, fee):
        return fee * 90 // 100 if plan == "STUDENT" else fee


class Payment:
    def __init__(self): 
        self.charges = []

    def charge(self, total):
        self.charges.append(total)
        return True
class MemoryStore:
    def __init__(self):
        self.rows = []
    def save(self, r): 
        self.rows.append(r)

class Sms:
    def __init__(self):
        self.messages=[]
    def send(self, r):
        self.messages.append(f"{r.student}, {r.course} eshte konfirmu per {r.cents // 100}, {r.cents % 100:02d} $ " )



class ReservationService:
    def __init__(self, course):
        self.course = course
        self.pricing, self.store = Pricing(), MemoryStore()
        self.payment, self.notifier = Payment(), Sms()
        self.charges, self.rows, self.messages = self.payment.charges, self.store.rows, self.notifier.messages


def Reserve(self, s):
    if self.courses.seats <= 0:
        return "Klasa FULL, ska ven"
    total = self.pricing.price(s.plan, self.course.fee)
    if not self.payment.charge(total):
        return "U REFUZUA"
    r = Reservation(s.name, self.course.title, total)
    self.course.seats -= 1
    self.store(r)
    self.notifier.send(r)
    return "U KONFIRMUA"

        
        
        