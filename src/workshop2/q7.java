package workshop2;
abstract class Shape {
    abstract double area();
}
class Circle extends Shape {
    double radius = 5;

    double area() {
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    double length = 67;
    double width = 42;

    double area() {
        return length * width;
    }
}
public class q7{
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}
