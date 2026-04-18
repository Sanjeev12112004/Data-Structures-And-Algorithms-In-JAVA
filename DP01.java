/* Introduction to DP (Eg fibonacci , O(2^n)------>O(n)) 
we use basically here memoization technique 
so our complexity will reduce from exponential to linear */

public class DP01 {

    public static int fib(int n, int dp[]) {
        if (n == 0 || n == 1) {
            return n;
        }
        if (dp[n] != 0) {// already calculated and strored
            return dp[n];
        }
        dp[n] = fib(n - 1, dp) + fib(n - 2, dp);
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int dp[] = new int[n + 1];
        System.out.println(fib(n, dp));
    }
}
