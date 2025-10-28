public class Dalinog_OOP_3 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle(3.5, 2);

        System.out.printf("Rectangle 1: width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f%n",
                r1.getWidth(), r1.getHeight(), r1.area(), r1.perimeter());

        System.out.printf("Rectangle 2: width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f%n",
                r2.getWidth(), r2.getHeight(), r2.area(), r2.perimeter());
    }
}

class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }

    public double area() { return width * height; }
    public double perimeter() { return 2 * (width + height); }

    @Override
    public String toString() {
        return String.format("Rectangle[width=%.2f,height=%.2f]", width, height);
    }
}
