from discounts import Discount, NoDiscount
from pricing_plans import PLANS


class PricingService:
    # vetem e gjen formulen per planin, nuk ka if sipas emrit te planit
    def __init__(self, plans=None):
        self.plans = dict(PLANS if plans is None else plans)
        self.default = NoDiscount()

    def register(self, plan, discount):
        if not isinstance(discount, Discount):
            raise TypeError("formula duhet ta implementoje Discount")
        self.plans[plan] = discount

    def price(self, plan, fee):
        discount = self.plans.get(plan, self.default)  # plan i panjohur, pa zbritje
        return discount.apply(fee)
