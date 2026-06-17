public abstract class Shape {

    protected String color = "white";
    protected boolean filled;

    // Default constructor
    public Shape() {
        this.color = "white";
        this.filled = false;
    }

    // Parameterized constructor
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    // scales the dimensions
    public abstract void resize(double factor);

    @Override
    public String toString() {
        return "Shape[color=" + color +
               ", filled=" + filled + "]";
    }
}