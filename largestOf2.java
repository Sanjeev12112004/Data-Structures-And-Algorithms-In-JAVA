
import java.util.*;

public class largestOf2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2;
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        if (n1 > n2) {
            System.out.println(n1 + "is largest"); 
        }else {
            System.out.println(n2 + "is largest");
        }
        sc.close();

    }

}
