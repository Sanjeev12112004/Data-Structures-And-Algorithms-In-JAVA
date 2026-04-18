
import java.util.*;

public class FunctionTwoSum {

    public static int TwoSum(int n1, int n2) {// function definition
        int result;
        result = (n1 + n2);
        return result;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, result;
        System.out.println("Enter two numbers");
        a = sc.nextInt();
        b = sc.nextInt();
        result = TwoSum(a, b);// function calling (bina object create kre b call kr skte hain)
        System.out.println(result);
    }

}
