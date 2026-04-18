
public class SwapFunction {

    public static void swap(int a, int b) {// java always uses call by value(pass by value)
        int temp = a;
        /*formal parameters always take copy of actual parameters              */
        a = b;
        /*so changes not shown in main method */
        b = temp;
        System.out.println("a=" + a);
        System.out.println("b=" + b);

    }

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        swap(a, b);
        // System.out.println("a=" + a);
        // System.out.println("b=" + b);

    }
}
