
import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);
        int p = x, q = y;

        while (q != 0) {
            int temp = q;
            q = p % q;
            p = temp;
        }

        int lcm;

        if (x == 0 || y == 0) {
            lcm = 0;
        } else {
            lcm = (x / p) * y;
        }

        System.out.println("LCM: " + lcm);
    }
}
