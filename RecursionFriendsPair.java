/* Friends Pairing Problem */

public class RecursionFriendsPair {

    public static int FriendsPair(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        return FriendsPair(n - 1) + (n - 1) * FriendsPair(n - 2);// single choice + (n-1)pairing choice
    }

    public static void main(String[] args) {
        System.out.println(FriendsPair(3));
    }
}
