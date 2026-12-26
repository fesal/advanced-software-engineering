from abc import ABC, abstractmethod


# interface: cdo formule e cmimit duhet ta kete metoden apply(fee)
class Discount(ABC):
    @abstractmethod
    def apply(self, fee):
        pass


class NoDiscount(Discount):
    def apply(self, fee):
        return fee


class PercentDiscount(Discount):
    def __init__(self, percent):
        self.percent = percent

    def apply(self, fee):
        return fee * (100 - self.percent) // 100
