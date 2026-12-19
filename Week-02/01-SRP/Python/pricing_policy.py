class PricingPolicy:
    # llogarit cmimin, nese financat e ndryshojne zbritjen ndryshohet vetem ketu

    def price(self, plan, fee):
        return fee * 90 // 100 if plan == "STUDENT" else fee
