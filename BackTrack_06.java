/* N Queens - print one solution 
 * Check if problem can be solved & print only 1 solution to N Queens problem
 */

public class BackTrack_06 {

    public static void PrintBoard(char board[][]) {
        System.out.println("__________CHESS BOARD_________");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean IsSafe(char board[][], int row, int col) {

        /*safe ke liye keval 3 direction we need to check */
        // vertical up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        // vertical left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;

    }

    public static boolean NQueens(char board[][], int row) {
        if (row == board.length) {
            // PrintBoard(board);
            count++;
            return true;
        }
        for (int j = 0; j < board.length; j++) {
            if (IsSafe(board, row, j)) {
                board[row][j] = 'Q';
                if (NQueens(board, row + 1)) {
                    return true;
                }

                board[row][j] = 'x'; // backtrack hone ke baad ush jagah sa Q hatana padega agr galat jagah place hua toh
            }
        }
        return false;
    }

    static int count = 0;

    public static void main(String[] args) {
        int n = 2;
        char board[][] = new char[n][n];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = 'x';
            }
        }
        if (NQueens(board, 0)) {
            System.out.println("Solution is possible");
            PrintBoard(board);
        } else {
            System.out.println("Solution is not possible");
        }
    }

    /* do same for knights */
}
