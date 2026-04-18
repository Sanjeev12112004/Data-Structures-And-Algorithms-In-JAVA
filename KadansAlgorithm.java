/* Best optimise solution for finding max sum of sub array ,--------> T.C=O(n) */
import java.util.*;

public class KadansAlgorithm {

    public static int MaxSubArraySum(int arr[]) {
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            cs = cs + arr[i];
            ms = Math.max(cs, ms);
            if (cs < 0) {
                cs = 0;
            }
            // ms = Math.max(cs, ms);
        }
        return ms;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l, max;
        System.out.println("Enter the length of array:");
        l = sc.nextInt();
        int arr[] = new int[l];
        System.out.println("Enter " + l + " elements:");
        for (int i = 0; i < l; i++) {
            arr[i] = sc.nextInt();
        }
        max = MaxSubArraySum(arr);
        System.out.println("Maximum sub array sum is: " + max);
        sc.close();
    }

}
