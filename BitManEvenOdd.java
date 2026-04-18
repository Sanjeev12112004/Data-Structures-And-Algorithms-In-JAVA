/*To check even odd*/
public class BitManEvenOdd {

    public static void EvenorOdd(int n) {
        int bitMask = 1;// 00000001
        if ((n & bitMask) == 0) {
            System.out.println(n + " is even");//LSE is zero
        } else {
            System.out.println(n + " is odd");//LSE is one
        }
    }

    public static void main(String[] args) {
        EvenorOdd(10);
        EvenorOdd(11);
    }
}
