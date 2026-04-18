
import java.util.*;

public class ProductFunction {

    public static int Product(int n1, int n2) {
        int result = (n1 * n2);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("Enter two number");
        a = sc.nextInt();
        b = sc.nextInt();
        int ans = Product(a, b);
        System.out.println("Product is" + ans);
        sc.close();
    }

}
