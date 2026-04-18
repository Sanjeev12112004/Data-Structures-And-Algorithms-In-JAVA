
public class BitManClearIthBit {

    public static int clearithbit(int n, int i) {
        int bitmask = ~(1 << i);// 1 shifted i places to the left
        return n & bitmask;// clear ith bit
    }

    public static int updateIthBit(int n, int i, int newBit) {
        n = clearithbit(n, i);// clear ith bit
        int bitmask = newBit << i;// 1 shifted i places to the left
        return n | bitmask;// set ith bit to newBit
    }

    public static void main(String[] args) {

        int n = 15;// 15 in binary is 1111
        // System.out.println(clearithbit(10, 1));
        System.out.println(updateIthBit(10, 2, 1));
    }
}
