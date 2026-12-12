from abc import ABC, abstractmethod


class DiscountPolicy(ABC):
    @abstractmethod
    def price(self, fee):
        pass


class PercentDiscount(DiscountPolicy):
    def __init__(self, percent):
        self.percent = percent

    def price(self, fee):
        return fee * (100 - self.percent) // 100


class PricingService:
    def __init__(self):
        self.plans = {
            "STANDARD": PercentDiscount(0),
            "STUDENT": PercentDiscount(10),
            "PROFESSOR": PercentDiscount(20),
            "ALUMNI": PercentDiscount(15),
            "STAFF": PercentDiscount(25),
        }

    def price(self, plan, fee):
        policy = self.plans.get(plan, PercentDiscount(0))
        return policy.price(fee)