
class TypePromotion {

    static void show(int x) {
        System.out.println("Type: int");
    }

    static void show(float x) {
        System.out.println("Type: float");
    }

    static void show(double x) {
        System.out.println("Type: double");
    }

    public static void main(String[] args) {

        byte a = 10, b = 20;
        Object result1 = a + b;

        System.out.println("byte + byte = " + result1);
        show(a + b);

        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;
        System.out.println("char + int = " + result2);
        show(ch + num);

        int x = 5;
        x *= 2.5;

        System.out.println("Compound assignment: " + x);

        int p = 10, q = 3;

        System.out.println("Integer division: " + (p / q));
        System.out.println("Floating division: " + (double) p / q);

        int large = 16777217;
        float f = large;

        System.out.println("Original int: " + large);
        System.out.println("Converted float: " + f);

        show(f);
    }
}
