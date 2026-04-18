
import java.util.*;

public class PrintPrimeRange {

    public static void RangePrime(int n) {
        for (int i = 2; i <= n; i++) {
            if (CheckPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean CheckPrime(int n) {
        boolean flag = true;
        if (n == 2) {
            return true;
        }
        for (int i = 2; i <= (int) Math.sqrt(n); i++) {
            if (n % i == 0) {
                flag = false;
                break;

            }
        }
        return flag;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r;
        System.out.println("Enter the last range");
        r = sc.nextInt();
        RangePrime(r);
        sc.close();

    }

}
