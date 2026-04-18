/* Print Binary string of n size without ones consecutive */

public class RecursionBinaryString {

    public static void BinaryString(int n, int lastPlace, String str) {
        //kaam 

        // if (lastPlace == 0) {
        //     BinaryString(n - 1, 0, str.append("0"));
        //     BinaryString(n - 1, 1, str.append("1"));
        // }
        // else
        // {
        //     BinaryString(n - 1, 0, str.append("0"));
        // }
        // base case
        if (n == 0) {
            System.out.println(str);
            return;
        }

        BinaryString(n - 1, 0, str + "0");
        if (lastPlace == 0) {
            BinaryString(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        String str = "";
        BinaryString(3, 0, str);
    }
}
