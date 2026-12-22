
import java.util.Scanner;

public class EvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int evenSum = 0;
        int oddSum = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                evenSum += digit;
            } else {
                oddSum += digit;
            }

            n = n / 10;
        }

        System.out.println("Even Digit Sum: " + evenSum);
        System.out.println("Odd Digit Sum: " + oddSum);
    }
}
