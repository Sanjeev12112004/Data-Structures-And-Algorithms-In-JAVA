/* Majority elment from given array */

import java.util.Scanner;

// import java.util.lang;
// import java.util.Arrays;
public class MajorityElement {

    public static int COUNT(int majority, int arr[]) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (majority == arr[i]) {
                count++;
            }
        }
        return count;
    }

    public static int Majority(int[] arr) {
        int max_count = Integer.MIN_VALUE;
        int majority = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == majority) {
                continue;
            }

            int crnt_count = COUNT(arr[i], arr);
            if (crnt_count > max_count) {
                max_count = crnt_count;
                majority = arr[i];
            }
        }

        return majority;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length:");

        int len = sc.nextInt();
        int arr[] = new int[len];
        System.out.println("Enter elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int major = Majority(arr);
        System.out.println("Majority element is " + major);
        sc.close();

    }

}
