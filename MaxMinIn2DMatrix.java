
/* Finding minimum and maximum in a in matrix */
import java.util.Scanner;

public class MaxMinIn2DMatrix {

    public static int Max(int arr[][]) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }

            }
        }
        return max;
    }

    public static int Min(int arr[][]) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (min > arr[i][j]) {
                    min = arr[i][j];
                }

            }
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  n ");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        System.out.println("Enter " + (n * n) + " elements:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Maximum element in the matrix is " + Max(arr));
        System.out.println("Minimum element  in the matrix is " + Min(arr));
        sc.close();

    }

}
