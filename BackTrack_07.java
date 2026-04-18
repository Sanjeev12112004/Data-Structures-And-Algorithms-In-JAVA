/* Print total number of ways from source to destination in nxm grids */

public class BackTrack_07 {

    public static int CountWays(int i, int j, int n, int m) {
        if (i == n - 1 && j == m - 1) {// condition for last cell
            return 1;
        } else if (i >= n || j >= n) {// Boundary uss case mein 0 ways   
            return 0;
        }
        int w1 = CountWays(i + 1, j, n, m);
        int w2 = CountWays(i, j + 1, n, m);
        return (w1 + w2);
    }

    public static void main(String[] args) {
        int n = 3, m = 3;
        System.out.println(CountWays(0, 0, n, m));
    }

}
