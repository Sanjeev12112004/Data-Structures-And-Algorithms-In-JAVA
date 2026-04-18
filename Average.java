
import java.util.*;

public class Average {

    public static void main(String[] args) {

        int a, b, c;
        double avg;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        avg = (a + b + c) / 3;
        System.out.println("Average is " + avg);
        sc.close();
    }
}
