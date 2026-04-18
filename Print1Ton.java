
import java.util.*;

public class Print1Ton {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, counter = 1;
        System.out.println("Enter the value of n");
        n = sc.nextInt();
        while (counter <= n) {
            System.out.println(counter);
            counter++;
        }
        sc.close();

    }
}
