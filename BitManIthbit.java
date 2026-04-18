
public class BitManIthbit {

    public static int getithbit(int n, int i) {
        int bitmask = 1 << i;// 1 shifted i places to the left
        if ((n & bitmask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {

        int n = 15;// 15 in binary is 1111
        System.out.println(getithbit(10, 3));
    }
}
