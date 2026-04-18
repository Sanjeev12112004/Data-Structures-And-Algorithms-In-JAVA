
public class DiagonalSum {// complexity O(n2)

    public static int diagonalSum1(int matrix[][]) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (i == j || (i + j) == matrix.length - 1) {
                    sum += matrix[i][j];
                }
            }
        }
        return sum;

    }

    public static int diagonalSum2(int matrix[][]) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];// primary diagonal sum
            if (i != matrix.length - i - 1  ) {
                sum += matrix[i][matrix.length - i - 1];// secondary diagonal sum

            }
        }
        return sum;

    }

    public static void main(String[] args) {
        int matrix[][] = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}};
        System.out.println(diagonalSum1(matrix));// both primary and secondary diagonal sum
        System.out.println(diagonalSum2(matrix)); // only primary diagonal sum
    }

}
