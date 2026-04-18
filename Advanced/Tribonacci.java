
import java.util.Scanner;

public class Tribonacci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0, b = 1, c = 1, d = 0, n;
        System.out.println("Enter no. of terms u want to print tribo series: ");
        n = sc.nextInt();
        System.out.print(a + " " + b + " " + c + " ");
        for (int i = 0; i <= (n - 3); i++) {
            a = b;
            b = c;
            c = d;
            d = (a + b + c);
            System.out.print(d + " ");
        }
        sc.close();
    }

}
