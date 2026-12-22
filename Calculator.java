
class Calculator {

    int add(int a, int b) {
        System.out.println("Two int overload");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("Two double overload");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("Int and double overload");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("Three values overload");
        return a + b + c;
    }

    int add(int... values) {
        System.out.println("Varargs overload");
        int sum = 0;

        for (int n : values)
            sum += n;

        return sum;
    }

    double area(double radius) {
        return 3.14 * radius * radius;
    }

    double area(double length, double width) {
        return length * width;
    }

    double area(double base, double height, boolean triangle) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(5, 10));
        System.out.println(c.add(5.5, 10.5));
        System.out.println(c.add(5, 10.5));
        System.out.println(c.add(1, 2, 3));
        System.out.println(c.add(1, 2, 3, 4, 5));

        // add(5, 10L): compilation error, no matching overload.
        // add('a', 1): int,int overload after char widening.
        // add(): varargs overload.

        System.out.println(c.add('a', 1));
        System.out.println(c.add());

        System.out.println("Circle: " + c.area(5));
        System.out.println("Rectangle: " + c.area(5, 10));
        System.out.println("Triangle: " + c.area(5, 10, true));
    }
}
