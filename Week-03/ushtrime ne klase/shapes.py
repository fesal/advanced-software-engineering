from abc import ABC, abstractmethod
from math import pi


class Shape(ABC):
    def __init__(self, color):
        self.color = color

    @abstractmethod
    def calculateArea(self):
        pass

    @abstractmethod
    def calculatePerimeter(self):
        pass


class Rectangle(Shape):
    def __init__(self, color, width, height):
        super().__init__(color)
        self.width = width
        self.height = height

    def calculateArea(self):
        return self.width * self.height

    def calculatePerimeter(self):
        return 2 * (self.width + self.height)


class Circle(Shape):
    def __init__(self, color, radius):
        super().__init__(color)
        self.radius = radius

    def calculateArea(self):
        return pi * self.radius ** 2

    def calculatePerimeter(self):
        return 2 * pi * self.radius


class Square(Rectangle):
    def __init__(self, color, side):
        super().__init__(color, side, side)


if __name__ == "__main__":
    shapes = [Rectangle("red", 5, 3), Circle("blue", 4), Square("green", 4)]

    for shape in shapes:
        print(
            f"{type(shape).__name__} ({shape.color}) | "
            f"Sipërfaqja {shape.calculateArea():.2f} | "
            f"Perimetri {shape.calculatePerimeter():.2f}"
        )
