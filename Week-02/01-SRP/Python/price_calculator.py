class PriceCalculator:
    """Llogarit çmimin në centë. Ndryshon kur Financat ndryshojnë formulën e zbritjes."""

    def price_for(self, student, course):
        fee = course.fee
        return fee * 90 // 100 if student.plan == "STUDENT" else fee
