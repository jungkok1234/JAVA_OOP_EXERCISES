public class Dalinog_OOP_4 {
    public static void main(String[] args) {
        Circle c1 = new Circle(3.0);
        Circle c2 = new Circle(2.5);

        System.out.printf("Circle 1: radius=%.2f, area=%.2f, circumference=%.2f%n",
                c1.getRadius(), c1.area(), c1.circumference());

    
        c1.setRadius(4.0);
        System.out.printf("Circle 1 (updated): radius=%.2f, area=%.2f, circumference=%.2f%n",
                c1.getRadius(), c1.area(), c1.circumference());

        System.out.printf("Circle 2: radius=%.2f, area=%.2f, circumference=%.2f%n",
                c2.getRadius(), c2.area(), c2.circumference());
    }
}

class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    public double area() { return Math.PI * radius * radius; }
    public double circumference() { return 2 * Math.PI * radius; }

    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f]", radius);
    }
}
