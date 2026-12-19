from abc import ABC, abstractmethod


# interface per studentin, vetem rezervimi
class Booking(ABC):
    @abstractmethod
    def reserve(self, student):
        ...
