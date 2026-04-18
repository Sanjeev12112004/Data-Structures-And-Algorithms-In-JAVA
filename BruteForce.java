

/*Maximum SubArray Sum By BRUTE FORCE ALGORITHM ---------->   T.C= O(n^3)  S.C=O(1)*/
import java.util.Scanner;

public class BruteForce {

    public static int MaxSubArraysSum(int arr[]) {
        int CurrentSum = 0;
        int MaxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                CurrentSum = 0;
                for (int k = start; k <= end; k++) {
                    CurrentSum += arr[k];
                }
                System.out.print(CurrentSum + " ");
                if (MaxSum < CurrentSum) {
                    MaxSum = CurrentSum;
                }
            }
        }
        return MaxSum;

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
        max = MaxSubArraysSum(arr);
        System.out.println("Maximum sub array sum is: " + max);
        sc.close();
    }
}
