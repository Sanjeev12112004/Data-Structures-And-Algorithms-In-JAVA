
import java.util.*;

public class Prime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        boolean flag = true;
        System.out.println("Enter Number");
        num = sc.nextInt();
        if (num == 1) {
            System.out.println("Co-prime");
        } else if (num > 1) {
            for (int i = 2; i <= (Math.sqrt(num)); i++) {// sqrt sa time complexity km aadhe pr final check ho jaega.
                if (num % i == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag == true) {
                System.err.println("Prime");
            } else {
                System.err.println("Not a Prime");
            }
        } else {
            System.err.println("You entered Zero or a negative number");
        }
        sc.close();
    }
}
