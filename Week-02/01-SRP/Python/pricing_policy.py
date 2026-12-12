class PricingPolicy:
    def price(self, course, student):
        fee = course.fee
        return fee * 90 // 100 if student.plan == "STUDENT" else fee