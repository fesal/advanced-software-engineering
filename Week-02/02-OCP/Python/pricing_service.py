from pricing_plans import PLANS, full_price


class PricingService:
    def price(self, plan, fee):
        return PLANS.get(plan, full_price)(fee)