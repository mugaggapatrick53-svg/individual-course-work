// ===== CUSTOM EXCEPTION =====
class InvalidShapeException extends Exception {
    public InvalidShapeException(String message) {
        super(message);
    }
}

// ===== ABSTRACT CLASS =====
abstract class Shape {
    protected String color;
    protected boolean filled;

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor) throws InvalidShapeException;

    public String toString() {
        return "Color=" + color + ", Filled=" + filled;
    }
}

// ===== TRIANGLE CLASS =====
class Triangle extends Shape {
    private double a, b, c;

    public Triangle(String color, boolean filled,
                    double a, double b, double c)
            throws InvalidShapeException {

        super(color, filled);

        if (a <= 0 || b <= 0 || c <= 0) {
            throw new InvalidShapeException("Sides must be positive.");
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidShapeException("Triangle inequality violated.");
        }

        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        a *= factor;
        b *= factor;
        c *= factor;
    }

    public String toString() {
        return "Triangle[" + a + ", " + b + ", " + c + "] " + super.toString();
    }
}

// ===== DRIVER CLASS =====
public class Main {
    public static void main(String[] args) {

        try {
            // VALID triangle
            Triangle t1 = new Triangle("Green", true, 3, 4, 5);
            System.out.println("Valid triangle created: " + t1);

            // INVALID triangle (this will trigger exception)
            Triangle t2 = new Triangle("Red", false, 2, 3, 6);

            System.out.println(t2);

        } catch (InvalidShapeException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("Program continues running...");
    }
}