/* Calculate the nth fibonacci number */

import java.util.*;

public class RecursionFib {

    public static int fib(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        int fnm1 = fib(n - 1);// fnm1 is the (n-1)th fibonacci number
        int fnm2 = fib(n - 2);// same as above
        int fn = fnm1 + fnm2;// fn is the nth fibonacci number
        return fn;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbetr :");
        int n = sc.nextInt();
        int result = fib(n);
        System.out.println("Result is : " + result);
        sc.close();
    }

}
