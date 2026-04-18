/* 0/1 knapsack using normal recursion 
But this is worst soln ever as time complexity will be O(2^n)

So we use advanced recursion called memoization*/

// public class DP06 {
//     public static int knapsack(int val[], int wt[], int W, int n) {
//         if (W == 0 || n == 0) {
//             return 0;
//         }
//         if (wt[n - 1] <= W) {// valid
//             //include
//             int ans1 = val[n - 1] + knapsack(val, wt, W - wt[n - 1], n - 1);
//             //exclude
//             int ans2 = knapsack(val, wt, W, n - 1);
//             return Math.max(ans1, ans2);
//         } else {
//             //exclude
//             return knapsack(val, wt, W, n - 1);
//         }
//     }
//     public static void main(String[] args) {
//         int val[] = { 15, 14, 10, 45, 30 };
//         int wt[] = { 2, 5, 1, 3, 4 };
//         System.out.println(knapsack(val, wt, 7, val.length));
//     }
// }
public class DP06 {

    public static int knapsack(int val[], int wt[], int W, int n) {
        if (W == 0 || n == 0) {
            return 0;
        }
        if (wt[n - 1] <= W) {//valid
            int ans1 = val[n - 1] + knapsack(val, wt, W - wt[n - 1], n - 1);
            int ans2 = knapsack(val, wt, W, n - 1);
            return Math.max(ans1, ans2);
        } else {
            return knapsack(val, wt, W, n - 1);
        }
    }

    public static void main(String[] args) {
        int val[] = {15, 14, 10, 45, 30};
        int wt[] = {2, 5, 1, 3, 4};
        int W = 7;
        System.out.println(knapsack(val, wt, W, val.length));
    }
}
