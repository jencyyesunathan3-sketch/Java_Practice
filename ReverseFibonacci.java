
import java.util.Scanner;

public class ReverseFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        long[] arr = new long[n];

        if (n >= 1) {
            arr[0] = 0;
        }

        if (n >= 2) {
            arr[1] = 1;
        }

        for (int i = 2; i < n; i++) {
            arr[i] = arr[i - 1] + arr[i - 2];
        }

        System.out.println("Reverse Fibonacci Series:");

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
