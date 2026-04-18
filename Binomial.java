
import java.util.*;

public class Binomial {

    public static int Factorial(int data) {
        int fact = 1;
        while (data != 0) {
            fact = fact * data;
            data--;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, r;
        System.out.println("Enter the value of n and r");
        n = sc.nextInt();
        r = sc.nextInt();
        float result = (float) (Factorial(n)) / ((Factorial(n - r)) * Factorial(r));
        System.out.println("Binomial Coefficient is: " + result);
        sc.close();
    }
}
