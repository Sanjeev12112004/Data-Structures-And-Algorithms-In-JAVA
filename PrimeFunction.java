
import java.util.*;

public class PrimeFunction {

    public static boolean CheckPrime(int n) {
        boolean flag = true;
        if (n == 2) {
            return true;
        }
        for (int i = 2; i <= (int) Math.sqrt(n); i++) {// optimization version sqrt root tk ni divide hua toh aage b nhi n hoga..
            if (n % i == 0) { // time complexity b reduce hoga....
                flag = false; // Math.sqrt() Mathematical library sa Math package use kiya jata hai...
                break; // n=sqrt(n)xsqrt(n\) strngs are object in java which is collection of characters;
                //strings are immutable in java
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter no. to check prime: ");
        num = sc.nextInt();
        if (num == 1) {
            System.err.println("Co-prime");
        } else {
            System.out.println(CheckPrime(num));
        }
        sc.close();
    }
}
