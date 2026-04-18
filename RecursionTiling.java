/* Tiling problem find the number oof ways to tile the floor */

public class RecursionTiling {

    public static int Tilling(int n) {// 2xn floor size
        // base case
        if (n == 1 || n == 0) {
            return 1;
        }
        //kaam
        // vertical choice

        int fnm1 = Tilling(n - 1);// 1x(n-1) floor size

        // horizontal choice
        int fnm2 = Tilling(n - 2);// 2x(n-2) floor size

        int Tways = fnm1 + fnm2;
        return Tways;

    }

    public static void main(String[] args) {
        System.out.println(Tilling(5));
    }

}
