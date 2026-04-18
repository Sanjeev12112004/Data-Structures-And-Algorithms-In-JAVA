
import java.util.Scanner;

public class InvertedPyramidHalf {

    public static void PatternPrint(int r, int c) {
        for (int i = r; i >= 1; i--) {
            for (int j = 1; j <= c; j++) {
                if (i > j) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r, c;
        System.out.println("Enter equal number of rows and columns");
        r = sc.nextInt();
        c = sc.nextInt();
        PatternPrint(r, c);
    }
}
