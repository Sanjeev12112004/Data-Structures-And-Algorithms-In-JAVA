/* Climbing stairs using normal recursion  t.c.=O(2^n)*/

public class DP03 {

    public static int CountWays(int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }
        return CountWays(n - 1) + CountWays(n - 2);
    }

    public static void main(String[] args) {
        System.out.println(CountWays(5));
    }

}
