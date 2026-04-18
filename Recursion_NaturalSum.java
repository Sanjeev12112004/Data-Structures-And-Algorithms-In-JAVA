/* Sum of first n natural numbers */

public class Recursion_NaturalSum {

    public static int NaturalSum(int n) {
        if (n == 1) {
            return n;
        }
        int snm1 = NaturalSum(n - 1);// Recursive call to find sum of (n-1) natural numbers
        int sum = n + snm1;
        return sum;
    }

    public static void main(String[] args) {
        int n = 10;
        int sum = NaturalSum(n);
        System.out.println("Sum of first " + n + " natural numbers is: " + sum);

    }

}
