package Lab07;

class Shape {
    public void area() {
        System.out.println("Calculating area of a shape...");
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void area() {
        double area = Math.PI * radius * radius;
        System.out.printf("Circle   | r = %.1f  → Area = %.2f%n", radius, area);
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width  = width;
    }

    @Override
    public void area() {
        double area = length * width;
        System.out.printf("Rectangle| l = %.1f, w = %.1f  → Area = %.2f%n", length, width, area);
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base   = base;
        this.height = height;
    }

    @Override
    public void area() {
        double area = 0.5 * base * height;
        System.out.printf("Triangle | b = %.1f, h = %.1f  → Area = %.2f%n", base, height, area);
    }
}

public class ShapeAreas {
    public static void main(String[] args) {
        Shape s1 = new Circle(7);
        Shape s2 = new Rectangle(5, 9);
        Shape s3 = new Triangle(6, 4);
        s1.area();
        s2.area();
        s3.area();
    }
}