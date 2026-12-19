from Shape import Shape


class Square(Shape):
    def __init__(self, color: str, side: float = 4.0):
        super().__init__(color)
        self.__side = side

    def calculate_area(self) -> float:
        return self.__side ** 2

    def calculate_perimeter(self) -> float:
        return 4 * self.__side
