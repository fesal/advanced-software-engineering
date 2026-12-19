import math
from abc import ABC, abstractmethod


class Shape(ABC):
    def __init__(self, color):
        self.color = color

    @abstractmethod
    def calculate_area(self):
        pass

    @abstractmethod
    def calculate_perimeter(self):
        pass


class Rectangle(Shape):
    def __init__(self, color, width, height):
        super().__init__(color)
        self.width = width
        self.height = height

    def calculate_area(self):
        return self.width * self.height

    def calculate_perimeter(self):
        return 2 * (self.width + self.height)


class Circle(Shape):
    def __init__(self, color, radius):
        super().__init__(color)
        self.radius = radius

    def calculate_area(self):
        return math.pi * self.radius * self.radius

    def calculate_perimeter(self):
        return 2 * math.pi * self.radius


class Square(Rectangle):
    def __init__(self, color, side):
        super().__init__(color, side, side)



# Krijimi i objekteve
rectangle = Rectangle("Red", 5, 10)
circle = Circle("Blue", 7)
square = Square("Green", 4)

# Testimi i Rectangle
print("RECTANGLE")
print("Color:", rectangle.color)
print("Area:", rectangle.calculate_area())
print("Perimeter:", rectangle.calculate_perimeter())

print("----------------")

# Testimi i Square
print("SQUARE")
print("Color:", square.color)
print("Area:", square.calculate_area())
print("Perimeter:", square.calculate_perimeter())

print("----------------")

# Testimi i Circle
print("CIRCLE")
print("Color:", circle.color)
print("Area:", circle.calculate_area())
print("Perimeter:", circle.calculate_perimeter())
