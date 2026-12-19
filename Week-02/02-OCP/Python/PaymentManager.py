class PaymentManager:

    def __init__(self):
        self.charges = []

    def add_payment(self, total):
        self.charges.append(total)