import unittest
from pricing_service import PricingService
from pricing_plans import PLANS, percent_off


class PricingTest(unittest.TestCase):
    def test_plans(self):
        pricing = PricingService()
        cases = [
            ("STANDARD", 10000, 10000),
            ("STUDENT", 10000, 9000),
            ("PROFESSOR", 10000, 8000),
            ("ALUMNI", 10000, 8500),
            ("OTHER", 10000, 10000),
            ("STUDENT", 10001, 9000),
        ]
        for plan, fee, expected in cases:
            with self.subTest(plan=plan, fee=fee):
                self.assertEqual(pricing.price(plan, fee), expected)
    def test_staff(self):
        pricing = PricingService()
        self.assertEqual(pricing.price("STAFF", 10000), 7500)
        self.assertEqual(pricing.price("STAFF", 12345), 9258)

    def test_new_plan_needs_only_registration(self):
        PLANS["TEST_PLAN"] = percent_off(50)
        try:
            self.assertEqual(PricingService().price("TEST_PLAN", 10000), 5000)
        finally:
            del PLANS["TEST_PLAN"]
