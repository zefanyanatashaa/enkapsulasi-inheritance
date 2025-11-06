package inheritance;

//Shape
abstract class Shape {
    public abstract double area();
}

//Triangle
class Triangle extends Shape {
    double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

//Rectangle
class Rectangle extends Shape {
    double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

//Circle
class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

//Main
public class Latihan3 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Triangle(10, 5),
            new Rectangle(4, 8),
            new Circle(3)
        };

        double totalArea = 0;
        for (Shape s : shapes) {
            double a = s.area();
            System.out.println("Luas: " + a);
            totalArea += a;
        }

        System.out.println("Total area semua shape: " + totalArea);
    }
}
