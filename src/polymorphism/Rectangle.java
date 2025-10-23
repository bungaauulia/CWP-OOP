package polymorphism;

// Subclass dari Shape
public class Rectangle extends Shape {
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Override method getArea()
    @Override
    public double getArea() {
        return width * height;
    }
}
