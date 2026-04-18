
import java.util.Scanner;

public class Matrix2D {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows in the matrix: ");
        int rows = sc.nextInt();
        System.out.println("Enter the number of columns in the matrix: ");
        int columns = sc.nextInt();
        int[][] matrix = new int[rows][columns];
        System.out.println("Enter the elements of the matrix: ");
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("The matrix is: ");
        for (int i = 0; i < rows; i++) {
            {
                for (int j = 0; j < columns; j++) {
                    System.out.print(matrix[i][j] + " ");// for search yaha pe bs if(matrix[i][j]==key) toh found
                }
                System.out.println();
            }
            sc.close();
        }
    }
}
