
import java.util.Scanner;

public class MergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter first array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter second array elements:");

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] c = new int[n + m];

        for (int i = 0; i < n; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            c[n + i] = b[i];
        }

        System.out.println("Merged Array:");

        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}
