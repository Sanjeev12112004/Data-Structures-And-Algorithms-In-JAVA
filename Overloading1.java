/*Eg. of Function overloading using 
 * parameters i.e,., 
    (1) Number of parameters
 */

public class Overloading1 {

    public static int sum(int a, int b) {
        return (a + b);
    }

    public static int sum(int a, int b, int c) {
        return (a + b + c);
    }

    public static void main(String[] args) {
        System.out.println(sum(3, 5));
        System.out.println(sum(3, 5, 1));
    }

}
