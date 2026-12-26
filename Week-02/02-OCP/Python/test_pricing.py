import unittest
from pricing_service import PricingService


class PricingTest(unittest.TestCase):
    def test_plans(self):
        pricing = PricingService()
        cases = [
            ("STANDARD", 10000, 10000),
            ("STUDENT", 10000, 9000),
            ("PROFESSOR", 10000, 8000),
            ("ALUMNI", 10000, 8500),
            ("STAFF", 10000, 7500),
            ("OTHER", 10000, 10000),
            ("STUDENT", 10001, 9000),
        ]
        for plan, fee, expected in cases:
            with self.subTest(plan=plan, fee=fee):
                self.assertEqual(pricing.price(plan, fee), expected)

    def test_staff_price_discards_fractional_cents(self):
        self.assertEqual(PricingService().price("STAFF", 12345), 9258)

    def test_negative_fee_is_rejected(self):
        with self.assertRaisesRegex(ValueError, "fee must be nonnegative"):
            PricingService().price("STANDARD", -1)

    def test_new_formula_can_be_configured_without_changing_service(self):
        class FixedPrice:
            def calculate(self, fee):
                return 5000

        pricing = PricingService({"SPONSOR": FixedPrice()})

        self.assertEqual(pricing.price("SPONSOR", 10000), 5000)
