import math

from Shape import Shape


class Circle(Shape):
    def __init__(self, color: str, radius: float):
        super().__init__(color)
        self.__radius = radius

    def calculate_area(self) -> float:
        return math.pi * self.__radius ** 2

    def calculate_perimeter(self) -> float:
        return 2 * math.pi * self.__radius
