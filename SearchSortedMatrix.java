
/*Staircase search for sorted matrix  */
public class SearchSortedMatrix {

    public static boolean StairCaseSearch(int matrix[][], int key) {

        int row = 0, col = matrix[0].length - 1;// Start from the top right corner of the matrix (0 to n-1)

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == key) {
                System.out.println("Element is present at index [" + row + "," + col + "]");
                return true;
            } else if (key < matrix[row][col]) {
                col--;
            } else {
                row++;
            }

        }
        System.out.println("Element is not present in the matrix");
        return false;
    }

    public static boolean StaircaseSearch2(int matrix[][], int key) {
        /* Bottom left approach */
        int row = matrix.length - 1;
        int col = 0;
        while (row >= 0 && col < matrix[0].length) {
            if (matrix[row][col] == key) {
                System.out.println("Element is present at index [" + row + "," + col + "]");
                return true;
            } else if (key < matrix[row][col]) {
                row--;
            } else {
                col++;
            }
        }
        System.out.println("Not found");
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {{10, 20, 30, 40},
        {15, 25, 35, 45},
        {27, 29, 37, 48},
        {32, 33, 39, 50}};
        int key = 33;
        StairCaseSearch(matrix, key);
        StaircaseSearch2(matrix, key);
    }

}
