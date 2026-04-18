/* Tribonacci using DP (recursion + memoization) */
import java.util.Arrays;

public class DPAQ1 {

    public static int Trib(int n, int dp[]) {
        if (n == 0 || n == 1 || n == 2) {
            return 0;
        }
        if (n == 3) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        dp[n] = Trib(n - 1, dp) + Trib(n - 2, dp) + Trib(n - 3, dp);
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 20;
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(Trib(n, dp));
    }
}
