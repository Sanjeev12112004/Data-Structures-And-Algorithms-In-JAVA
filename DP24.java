/* Count the no. of BSTs possible for given number of nodes , O(n^2)

this question is exactly same as catalan's  number so we use the exactly same ditto code for this problem*/

public class DP24 {

    public static int countBST(int n) {
        int dp[] = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i < n + 1; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(countBST(4));
    }

}
