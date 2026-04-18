/* Factorial usinf=g recursion */

public class RecursionFact {

    public static int fact(int n) {
        if (n == 0) {
            return 1;
        }
        int fnm1 = fact(n - 1);// Recursive call
        int fn = n * fnm1;
        return fn;
    }

    public static void main(String[] args) {
        int n = 3;
        int result = fact(n);
        System.out.println("Factorial of " + n + " is " + result);
    }
}
