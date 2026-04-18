/* Flood Fill algorithm , leetcode 733 prblem no.
time complexity=O(mXn)*/

public class Graphs20 {

    public static void Print(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void helper(int[][] image, int sr, int sc, int color, boolean visit[][], int orgCol) {
        if (sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || visit[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }
        visit[sr][sc] = true;
        image[sr][sc] = color;
        helper(image, sr, sc - 1, color, visit, orgCol);// left
        helper(image, sr, sc + 1, color, visit, orgCol);// right
        helper(image, sr + 1, sc, color, visit, orgCol);// up
        helper(image, sr - 1, sc - 1, color, visit, orgCol);// down
    }

    public static void floodFill(int image[][], int sr, int sc, int color) {
        boolean visit[][] = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, visit, image[sr][sc]);
    }

    public static void main(String[] args) {
        int image[][] = {{1, 1, 1},
        {1, 1, 0},
        {1, 0, 1}};
        Print(image);
        System.out.println();
        int sr = 1;
        int sc = 1;
        int color = 2;
        floodFill(image, sr, sc, color);
        Print(image);
    }

}
