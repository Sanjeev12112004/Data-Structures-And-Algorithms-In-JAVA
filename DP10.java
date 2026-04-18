/* Unbounded Knapsack , here t.c will be same. 
simple logic is that if we have multiple items then there is no logic of doing i-1 items while including it
so we simply write int p1 = v + dp[i][j - w] , and this is the only change required*/
public class DP10 {

    public static int knapsackTabulation(int val[], int wt[], int W) {
        int n = val.length;
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = 0;
        }
        for (int j = 0; j < dp[0].length; j++) {
            dp[0][j] = 0;
        }

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < W + 1; j++) {
                int v = val[i - 1];
                int w = wt[i - 1];

                if (w <= j) {
                    int p1 = v + dp[i][j - w];
                    int p2 = dp[i - 1][j];
                    dp[i][j] = Math.max(p1, p2);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        Print(dp);
        return dp[n][W];
    }

    public static void Print(int dp[][]) {
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int val[] = {15, 14, 10, 45, 30};
        int wt[] = {2, 5, 1, 3, 4};
        int W = 7;
        System.out.println(knapsackTabulation(val, wt, W));
    }
}
