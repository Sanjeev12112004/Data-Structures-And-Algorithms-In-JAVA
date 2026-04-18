/* You are given a 0-indexed 2D integer matrix grid of size n * n with values in the range [1, n2]. Each integer appears exactly once except a which appears twice and b which is missing. The task is to find the repeating and missing numbers a and b.

Return a 0-indexed integer array ans of size 2 where ans[0] equals to a and ans[1] equals to b */

import java.util.Scanner;

public class Leetcode2965 {

    public static boolean GET(int key, int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (key == arr[i][j]) {
                    return true;
                }
            }
        }
        return false;

    }

    public static int MissingElement(int arr[][]) {
        for (int i = 1; i <= (arr.length * arr.length); i++) {
            boolean miss = GET(i, arr);
            if (miss == false) {
                return i;
            }
        }
        return -1;
    }

    public static boolean Check(int key, int[][] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == key) {
                    count++;
                }
            }
        }
        return count == 2;
    }

    public static int RepeatedElement(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {
                int key = arr[i][j];
                boolean flag = Check(key, arr);
                if (flag) {
                    return key;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int repeat = RepeatedElement(arr);// Repeated element
        int miss = MissingElement(arr);// Missing element
        System.out.println("[" + repeat + "," + miss + "]");
        sc.close();
    }

}
