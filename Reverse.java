
import java.util.*;

public class Reverse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, rev = 0, l;
        System.out.println("Enter any number: ");
        num = sc.nextInt();
        while (num != 0) {
            l = num % 10;
            rev = rev * 10 + l;
            num = num / 10;
        }
        System.out.println("Reverse is " + rev);
        sc.close();

    }

}
