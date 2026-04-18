
import java.util.Scanner;

public class PATTERN_TEST {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }

            int val = i;
            for (int j = 0; j < i; j++) {
                System.out.print(val++ + " ");
            }

            val -= 2;
            for (int j = 0; j < i - 1; j++) {
                System.out.print(val-- + " ");
            }

            System.out.println();
        }
    }
}