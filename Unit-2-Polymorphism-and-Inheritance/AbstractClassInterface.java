abstract class Shape {
    abstract double area();

    void display() {
        System.out.println("Area = " + area());
    }
}

interface Printable {
    void printType();
}

class Circle extends Shape implements Printable {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    public void printType() {
        System.out.println("Shape: Circle");
    }
}

public class AbstractClassInterface {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        circle.printType();
        circle.display();
    }
}