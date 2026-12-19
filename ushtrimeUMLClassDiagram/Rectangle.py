from Shape import Shape


class Rectangle(Shape):
    def __init__(self, color: str, width: float, height: float):
        super().__init__(color)
        self.__width = width
        self.__height = height

    def calculate_area(self) -> float:
        return self.__width * self.__height

    def calculate_perimeter(self) -> float:
        return 2 * (self.__width + self.__height)
