
import java.util.*;

public class EvenOddPrint {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your limit: ");
        int limit = sc.nextInt();
        int Sum1 = 0, Sum2 = 0;
        for (int i = 0; i <= limit; i++) {
            if (i % 2 == 0) {
                Sum1 = Sum1 + i; 
            }else {
                Sum2 = Sum2 + i;
            }
        }
        System.out.println("Even Sum: " + Sum1 + " OddSum: " + Sum2);
        sc.close();
    }

}
