/* x^n more optimised vrersion       T.C.=O(logn)*/

public class RecursionPow2 {

    public static int Pow2(int x, int n) {

        if (n == 0) {// base case
            return 1;
        }
        // int evenhalf = (Pow2(x, n / 2)) * Pow2(x, n / 2);// if n is even T.C.=O(n) abhi bhi hai ye dur hoga jab 
        // pow2 ko ek baar call krke usi ko use krenge....

        int halfpow = Pow2(x, n / 2);// T.C.=O(logn) because we are dividing n by 2 in each call
        int evenhalf = halfpow * halfpow;
        // n if odd
        if (n % 2 != 0) {
            evenhalf = x * evenhalf;
        }
        return evenhalf;

    }

    public static void main(String[] args) {
        System.out.println(Pow2(2, 10));
    }

}
