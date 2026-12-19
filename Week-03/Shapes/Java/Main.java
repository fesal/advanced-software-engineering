public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle("Blue", 5, 3);
        Square square = new Square("Red", 4);
        Circle circle = new Circle("Green", 2);

        printShape("Rectangle", rectangle);
        printShape("Square", square);
        printShape("Circle", circle);
    }

    static void printShape(String name, Shape shape) {
        System.out.println(name + " (" + shape.getColor() + ")");
        System.out.println("Area: " + shape.calculateArea());
        System.out.println("Perimeter: " + shape.calculatePerimeter());
    }
}
