
import java.util.*;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, p = 1;
        System.out.println("Enter num");
        num = sc.nextInt();
        while (num != 0) {
            p = p * num;
            num--;
        }
        System.out.println("Factorial is :" + p);
        sc.close();
    }
}
