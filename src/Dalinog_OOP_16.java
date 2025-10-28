public class Dalinog_OOP_16 {
    public static void main(String[] args) {
        Shape rect = new Rectangle(4.0, 5.0);
        Shape circ = new Circle(3.0);
        Shape tri  = new Triangle(3.0, 4.0, 5.0);

        System.out.printf("Rectangle: area=%.2f, perimeter=%.2f%n", rect.area(), rect.perimeter());
        System.out.printf("Circle: area=%.2f, perimeter=%.2f%n", circ.area(), circ.perimeter());
        System.out.printf("Triangle: area=%.2f, perimeter=%.2f%n", tri.area(), tri.perimeter());
    }
}

abstract class Shape {
    // calculate area
    public abstract double area();

    // calculate perimeter (or circumference)
    public abstract double perimeter();
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width  = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public void setWidth(double width) { this.width = Math.max(0.0, width); }
    public void setHeight(double height) { this.height = Math.max(0.0, height); }

    @Override
    public double area() { return width * height; }

    @Override
    public double perimeter() { return 2 * (width + height); }

    @Override
    public String toString() {
        return String.format("Rectangle[w=%.2f,h=%.2f]", width, height);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = Math.max(0.0, radius);
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = Math.max(0.0, radius); }

    @Override
    public double area() { return Math.PI * radius * radius; }

    @Override
    public double perimeter() { return 2 * Math.PI * radius; }

    @Override
    public String toString() {
        return String.format("Circle[r=%.2f]", radius);
    }
}

class Triangle extends Shape {
    private double a, b, c; // side lengths

    public Triangle(double a, double b, double c) {
        this.a = Math.max(0.0, a);
        this.b = Math.max(0.0, b);
        this.c = Math.max(0.0, c);
        if (!isValid()) throw new IllegalArgumentException("Invalid triangle sides");
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    public void setSides(double a, double b, double c) {
        this.a = Math.max(0.0, a);
        this.b = Math.max(0.0, b);
        this.c = Math.max(0.0, c);
        if (!isValid()) throw new IllegalArgumentException("Invalid triangle sides");
    }

    private boolean isValid() {
        return a + b > c && a + c > b && b + c > a && a > 0 && b > 0 && c > 0;
    }

    @Override
    public double area() {
        double s = perimeter() / 2.0;
        // Heron's formula
        double val = s * (s - a) * (s - b) * (s - c);
        return val <= 0 ? 0.0 : Math.sqrt(val);
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }

    @Override
    public String toString() {
        return String.format("Triangle[a=%.2f,b=%.2f,c=%.2f]", a, b, c);
    }
}
