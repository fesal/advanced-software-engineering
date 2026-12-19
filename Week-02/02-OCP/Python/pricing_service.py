from dataclasses import dataclass
from typing import Mapping, Protocol


class PricingRule(Protocol):
    """Contract implemented by every pricing formula."""

    def calculate(self, fee: int) -> int:
        ...


@dataclass(frozen=True)
class PercentageDiscount:
    discount: int

    def __post_init__(self):
        if not 0 <= self.discount <= 100:
            raise ValueError("discount must be between 0 and 100")

    def calculate(self, fee: int) -> int:
        return fee * (100 - self.discount) // 100


DEFAULT_PLANS = {
    "STANDARD": PercentageDiscount(0),
    "STUDENT": PercentageDiscount(10),
    "PROFESSOR": PercentageDiscount(20),
    "ALUMNI": PercentageDiscount(15),
    "STAFF": PercentageDiscount(25),
}


class PricingService:
    def __init__(self, plans: Mapping[str, PricingRule] | None = None):
        self._plans = dict(DEFAULT_PLANS)
        if plans is not None:
            self._plans.update(plans)
        self._fallback = PercentageDiscount(0)

    def price(self, plan: str, fee: int) -> int:
        if fee < 0:
            raise ValueError("fee must be nonnegative")
        rule = self._plans.get(plan, self._fallback)
        return rule.calculate(fee)
