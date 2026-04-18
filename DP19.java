/*String Conversion , (Variation of LCS question )--> 
so its time complexity will also same: t.c.=O(nxm) */

public class DP19 {

    public static int LCS(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int dp[][] = new int[n + 1][m + 1];

        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
            }
        }

        //logic
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        String s1 = "abcdef";
        String s2 = "aceg";

        int lcs = LCS(s1, s2);
        System.out.println("Insert operations: " + (s1.length() - lcs));
        System.out.println("Delete Operations: " + (s2.length() - lcs));
    }
}