// klase abstrakte, nuk mund te krijohet direkt me new Shape(...)
public abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    // cdo forme e ka formulen e vet
    public abstract double calculateArea();

    public abstract double calculatePerimeter();
}
