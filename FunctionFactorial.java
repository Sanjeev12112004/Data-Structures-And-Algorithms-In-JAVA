
import java.util.*;

public class FunctionFactorial {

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
        int num;
        System.err.println("Enter number");
        num = sc.nextInt();
        int result = Factorial(num);
        System.err.println("Factorial is " + result);
        sc.close();
    }
}
