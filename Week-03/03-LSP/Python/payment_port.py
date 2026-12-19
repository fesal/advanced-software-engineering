from abc import ABC, abstractmethod


class PaymentPort(ABC):
    @abstractmethod
    def charge(self, cents: int) -> bool:
        """Pranon çdo shumë pozitive në centë dhe refuzon zero e vlerat negative."""
        ...
