
import java.util.Scanner;

public class DecimalToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String octal = "";

        if (n == 0) {
            octal = "0";
        }

        while (n > 0) {
            int rem = n % 8;
            octal = rem + octal;
            n = n / 8;
        }

        System.out.println("Octal: " + octal);
    }
}

