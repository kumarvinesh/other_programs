// Base class
class Shape {
    void area() { // This method will be overridden
        System.out.println("Calculating area...");
    }
}

// Derived class Rectangle
class Rectangle extends Shape {
    double length, width;

    // Constructor to initialize values
    Rectangle(double l, double w) {
        this.length = l;
        this.width = w;
    }

    // Overriding the area method
    @Override
    void area() {
        double a = length * width;
        System.out.println("Area of Rectangle: " + a);
    }
}

// Derived class Circle
class Circle extends Shape {
    double radius;
    final double pi = 3.14;

    // Constructor to initialize value
    Circle(double r) {
        this.radius = r;
    }

    // Overriding the area method
    @Override
    void area() {
        double a = pi * radius * radius;
        System.out.println("Area of Circle: " + a);
    }
}

// Main class to test polymorphism
public class polyExample1 {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(22.0, 3.5); 
        Shape s2 = new Circle(10.5); 

        s1.area();
        s2.area();
    }
}
