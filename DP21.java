/* Catalan's number using normal recursion  */

public class DP21 {

    public static int catalan(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int ans = 0;
        for (int i = 0; i <= (n - 1); i++) {
            ans += catalan(i) * catalan(n - i - 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(catalan(n));
    }
}
// stack will overflow for large number like n=30 systen will freeze hence we use dp
