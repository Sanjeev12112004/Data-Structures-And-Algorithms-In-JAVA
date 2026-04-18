
import java.util.*;

public class ContinueEg {

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Enter your number: ");
            n = sc.nextInt();
            if (n % 10 == 0) {
                continue;
            }
            System.out.println("Number is " + n);

        } while (true);
    }

}
