
import java.util.*;

public class BreakEg {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            n = sc.nextInt();
            System.out.println("Num is " + n);
            if (n % 10 == 0) {
                System.out.println("Break divisible by 10");
                break;
            }
        } while (true);
        sc.close();
    }

}
