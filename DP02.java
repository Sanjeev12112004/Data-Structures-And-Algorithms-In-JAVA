/* Fibonacci (Using tabulation method)
In tabulattion basically we dont use recursions , we use iterations of dynamic programming

Again time complexity will remain same in both mehods however memoization will more intuitive*/

public class DP02 {

    public static int fibTabulation(int n) {
        int dp[] = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(fibTabulation(5));
    }
}
