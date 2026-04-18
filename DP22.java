/* Catalan' number using recursion+memoization this will have comparitively less time complexity 
as compare to previous normal recursion */

import java.util.Arrays;

public class DP22 {

    public static int catalan(int n, int dp[]) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        int ans = 0;
        for (int i = 0; i < (n - 1); i++) {
            ans += catalan(i, dp) * catalan(n - i - 1, dp);
        }
        return dp[n] = ans;
    }

    public static void main(String[] args) {
        int n = 30;
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);
        System.out.println(catalan(n, dp));
    }
}
// using memoization this easily calculate the catalans number n=30;
