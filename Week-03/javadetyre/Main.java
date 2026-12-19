public class Main {
    public static void main(String[] args) {
        // te gjitha ruhen si Shape, secila e llogarit vete siperfaqen dhe perimetrin
        Shape[] shapes = {
            new Rectangle("e kuqe", 5, 4),
            new Square("e kalter", 4),
            new Circle("e gjelber", 3)
        };

        for (Shape s : shapes) {
            System.out.printf("%-10s %-10s siperfaqja %8.2f  perimetri %8.2f%n",
                s.getClass().getSimpleName(), s.getColor(),
                s.calculateArea(), s.calculatePerimeter());
        }
    }
}
