/* Edit Distance: Similar to LCS Code,,  T.C.=O(nxm) */

public class DP18 {

    public static int EditDis(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        int dp[][] = new int[n + 1][m + 1];
        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                if (i == 0) {
                    dp[i][j] = j;
                }
                if (j == 0) {
                    dp[i][j] = i;
                }
            }
        }

        //logic
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // ans
                    int a1 = dp[i][j - 1];// add operation
                    int a2 = dp[i - 1][j];// subtract operation
                    int a3 = dp[i - 1][j - 1];// replace opertation

                    dp[i][j] = Math.min(a1, Math.min(a2, a3)) + 1;
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        String s1 = "intention";
        String s2 = "execution";
        System.out.println(EditDis(s1, s2));
    }
}
