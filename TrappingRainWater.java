/*In this question we have to findout the trapp water ,assuming width of bar is 1 unit
 * imp. condns  for water trap:
 * 1) There must be minimum of three bars
 * 2) Bars cannot be ascending or descending , must arbitrary
 * 3) We need to find maxm height bar from both right and left end of each bar;
 */
import java.util.*;

public class TrappingRainWater {

    public static int TrappedRainWater(int height[]) {
        int n = height.length;
        int Left[] = new int[n]; //maximum height from each side from left (Auxiliary Array)
        int Right[] = new int[n];// maxm height from each side from right
        Left[0] = height[0];
        Right[n - 1] = height[n - 1];
        for (int i = 1; i < n; i++) {
            Left[i] = Math.max(height[i], Left[i - 1]);
        }
        for (int j = n - 2; j >= 0; j--) {
            Right[j] = Math.max(height[j], Right[j + 1]);
        }
        int trapWater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(Left[i], Right[i]);
            trapWater += waterLevel - height[i];
        }
        return trapWater;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int l, TW;
        // System.out.println("Enter the no. of bars:");
        // l = sc.nextInt();
        // int height[] = new int[l];
        // System.out.println("Enter height of bars");
        // for (int i = 0; i < l; i++) {
        //     height[i] = sc.nextInt();
        // }
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        int TW = TrappedRainWater(height);
        System.out.println("Trapped water is : " + TW);
        sc.close();
    }
}
