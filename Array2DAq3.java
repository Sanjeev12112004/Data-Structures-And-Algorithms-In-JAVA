
import java.util.Scanner;

public class Array2DAq3 {

    public static void PrintTranspose(int[][] matrix) {
        for (int i = 0; i < matrix[0].length; i++) {//columns
            for (int j = 0; j < matrix.length; j++) {//rows
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }

    public static void Print(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {//rows
            for (int j = 0; j < matrix[0].length; j++) {//
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int rows = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter the elements of the matrix: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        Print(matrix);
        System.out.println("Transpose of the matrix: ");
        PrintTranspose(matrix);
        sc.close();
    }
}
