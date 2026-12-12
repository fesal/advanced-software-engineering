class PricingService:
    def price(self, plan, fee):
        if plan == "STUDENT":
            return fee * 90 // 100
        if plan == "PROFESSOR":
            return fee * 80 // 100
        if plan == "ALUMNI":
            return fee * 85 // 100
        return fee
