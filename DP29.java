/*Minimum Partioning : (Variation of 0|1 knapsack ) 
therefore time complexity will be same i.e., O(nxW) */

public class DP29 {

    public static int minPartitions(int arr[]) {
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        int W = sum / 2;
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 1; i < (n + 1); i++) {
            for (int j = 1; j < (W + 1); j++) {
                if (arr[i - 1] <= j) {
                    int p1 = arr[i - 1] + dp[i - 1][j - arr[i - 1]];
                    int p2 = dp[i - 1][j];

                    dp[i][j] = Math.max(p1, p2);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        int sum1 = dp[n][W];
        int sum2 = sum - sum1;

        return Math.abs(sum1 - sum2);
    }

    public static void main(String[] args) {
        int arr[] = {1, 6, 11, 5};
        System.out.println(minPartitions(arr));
    }
}

/* one more variation of this question is that can we partition in two set such that mindiff will be zero

think about it and solve by yourself H.W.*/
