
import java.util.Scanner;

public class LinearSearch_Matrix {

    public static void LinearSearch(int arr[][], int key) {
        int a = 0, b = 0;
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == key) {
                    a = i;
                    b = j;
                }
            }
        }
        System.out.println("Key found at row=" + (a + 1) + "column=" + (b + 1));
    }

    public static void Print(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the equal no. of rows and columns");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        System.out.println("Enter the elements of the matrix");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Inputed array is :");
        Print(arr);
        System.out.println("Enter key u want to search");
        int key = sc.nextInt();
        LinearSearch(arr, key);
        sc.close();
    }
}
