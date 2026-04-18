
/* 2d array matrix multiplication*/
import java.util.Scanner;

public class Array2DMatrixproduct {

    public static void MatrixProduct(int[][] matrix1, int[][] matrix2) {
        int sum = 0;
        int matrix3[][] = new int[matrix1.length][matrix2[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix2[0].length; j++) {
                for (int k = 0; k < matrix2.length; k++) {
                    sum = sum + matrix1[i][k] * matrix2[k][j];

                }
                matrix3[i][j] = sum;
                sum = 0;
            }
        }
        System.out.println("Product will be:");
        for (int i = 0; i < matrix3.length; i++) {
            for (int j = 0; j < matrix3[0].length; j++) {
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void Display(int[][] matrix1, int[][] matrix2) {
        System.out.println("First Matrix: ");
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Second Matrix: ");
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++) {
                System.out.print(matrix2[i][j] + " ");
            }
            System.out.println();

        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n i.e.,equal rows and columns for the first matrix: ");
        int n = sc.nextInt();
        System.out.println("Enter the value of m i.e.,equal rows and columns for the second matrix:");
        int m = sc.nextInt();
        int[][] matrix1 = new int[n][n];
        int[][] matrix2 = new int[m][m];
        System.out.println("Enter the elements of the first matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the elements of the second matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
        Display(matrix1, matrix2);
        if (n == m) {
            MatrixProduct(matrix1, matrix2);
        } else {
            System.out.println("Matrix product is not possible");
        }
        sc.close();
    }
}
