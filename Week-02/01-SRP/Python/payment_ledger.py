class PaymentLedger:
    def __init__(self):
        self.charges = []

    def charge(self, cents):
        self.charges.append(cents)