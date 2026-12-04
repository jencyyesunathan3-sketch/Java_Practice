
import java.util.Scanner;

class BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int num1 = Integer.parseInt(a, 2);
        int num2 = Integer.parseInt(b, 2);

        int sum = num1 + num2;

        System.out.println("Addition in Octal: " + Integer.toOctalString(sum));

        sc.close();
    }
}
