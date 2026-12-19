from abc import ABC, abstractmethod


# interface per administratorin, vendet dhe numri i rezervimeve
class Administration(ABC):
    @abstractmethod
    def add_seats(self, number):
        ...

    @abstractmethod
    def count(self):
        ...
