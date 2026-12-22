
import java.util.Scanner;

public class ThirdLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int x = arr[i];

            if (x == first || x == second || x == third) {
                continue;
            }

            if (x > first) {
                third = second;
                second = first;
                first = x;
            } else if (x > second) {
                third = second;
                second = x;
            } else if (x > third) {
                third = x;
            }
        }

        if (third == Integer.MIN_VALUE) {
            System.out.println("Third largest distinct element does not exist");
        } else {
            System.out.println("Third Largest: " + third);
        }
    }
}
