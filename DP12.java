/*Rod cutting (variation of unbounded knapsack) */

 /* here time complexity will be O(nxrodLength) */
public class DP12 {

    public static int RodCut(int rodLength, int len[], int price[]) {
        int n = len.length;
        int dp[][] = new int[n + 1][rodLength + 1];
        for (int i = 0; i < n + 1; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i < rodLength + 1; i++) {
            dp[0][i] = 0;
        }

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < rodLength + 1; j++) {
                if (len[i - 1] <= j) {//valid
                    //include
                    int v1 = price[i - 1] + dp[i][j - len[i - 1]];
                    //exclude
                    int v2 = dp[i - 1][j];

                    dp[i][j] = Math.max(v1, v2);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        Print(dp);
        return dp[n][rodLength];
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
        int rodLength = 8;
        int len[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int prices[] = {1, 5, 8, 9, 10, 17, 17, 20};
        System.out.println(RodCut(rodLength, len, prices));
    }
}
