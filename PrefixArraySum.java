

/*Maximum SubArray Sum By PREFIX ARRAY ALGORITHM   --------->   Here complexity T.C.= O(n^2)*/
import java.util.Scanner;

public class PrefixArraySum {

    public static int MaxSubArraysSum(int arr[]) {
        int CurrentSum = 0;
        int MaxSum = Integer.MIN_VALUE;

        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                CurrentSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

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
