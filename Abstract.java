
abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    void area() {
        int r = 5;
        double result = 3.14 * r * r;

        System.out.println("Area of Circle: " + result);
    }
}

class Rectangle extends Shape {
    void area() {
        int l = 10;
        int b = 5;

        System.out.println("Area of Rectangle: " + (l * b));
    }
}

public class Abstract {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.area();
        r.area();
    }
}

