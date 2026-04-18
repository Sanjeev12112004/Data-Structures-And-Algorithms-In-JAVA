
import java.util.*;

public class EvenOdd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter any number");
        num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Even"); 
        }else {
            System.out.println("Odd");
        }
        sc.close();

    }
}
