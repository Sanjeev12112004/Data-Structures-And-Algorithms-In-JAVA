
import java.util.*;

public class LargestOf3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c, max = 0;
        System.out.println("Enter any three no.");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        if (a > b) {
            if (a > c) {
                max = a;
            } else {
                max = c;
            }
        } else {
            if (b > c) {
                max = b;
            } else {
                max = c;
            }

        }
        System.out.println(max);
        sc.close();
    }
}
