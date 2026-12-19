from abc import ABC, abstractmethod


class Shape(ABC):
    def __init__(self, color: str):
        self._color = color

    @abstractmethod
    def calculate_area(self) -> float:
        pass

    @abstractmethod
    def calculate_perimeter(self) -> float:
        pass
