/* Print the length of String without using length() function */

public class RecursionAQ3 {

    public static void CalcLength(String str, int i) {
        if (str.charAt(i) == '*') {
            //return i;
            System.out.println(i);
            return;
        }
        CalcLength(str, i + 1);

    }

    public static void main(String[] args) {
        String str = "Hello";
        String str2 = str + "*";
        CalcLength(str2, 0);

    }
}
