public class Shapes {
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Rectangle(3, 4),
            new Triangle(6, 4)
        };

        System.out.println("=== Before Resize ===");
        for (Shape s : shapes) {
            s.printInfo();
            System.out.println();
        }

        // Resize
        for (Shape s : shapes) {
            if (s instanceof Resizable r) {
                r.resize(1.5);
            }
        }

        System.out.println("=== After Resize ===");
        for (Shape s : shapes) {
            s.printInfo();
            System.out.println();
        }
    }
}

/* ===== OTHER CLASSES ===== */

abstract class Shape {
    public abstract double area();
    public abstract double perimeter();

    public void printInfo() {
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

interface Resizable {
    void resize(double factor);
}

/* ===== Circle ===== */

class Circle extends Shape implements Resizable {
    private double radius;

    public Circle(double radius) { this.radius = radius; }

    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public void resize(double factor) { radius *= factor; }
}

/* ===== Rectangle ===== */

class Rectangle extends Shape implements Resizable {
    private double width, height;

    public Rectangle(double width, double height) {
        this.width = width; this.height = height;
    }

    @Override public double area() { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
    @Override public void resize(double factor) { width *= factor; height *= factor; }
}

/* ===== Triangle ===== */

class Triangle extends Shape implements Resizable {
    private double base, height;

    public Triangle(double base, double height) {
        this.base = base; this.height = height;
    }

    @Override public double area() { return 0.5 * base * height; }
    @Override public double perimeter() { return base * 3; }  
    @Override public void resize(double factor) { base *= factor; height *= factor; }
}
