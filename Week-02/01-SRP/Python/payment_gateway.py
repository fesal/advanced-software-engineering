class InMemoryPaymentGateway:
    # pagesat ruhen ne nje liste, nuk ka pagesa reale

    def __init__(self):
        self.charges = []

    def charge(self, cents):
        self.charges.append(cents)
        return True
