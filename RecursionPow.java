/* Calculate x raise to power n without using pow function */

public class RecursionPow {

    public static int Pow(int x, int n) {
        if (n == 1) {// base case
            return x;
        }
        return x * Pow(x, n - 1);
    }

    public static void main(String[] args) {
        System.out.println(Pow(2, 10)); // Output: 8

    }

}
