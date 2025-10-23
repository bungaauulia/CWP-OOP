package polymorphism;

// Subclass dari Shape
public class Circle extends Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Override method getArea()
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
