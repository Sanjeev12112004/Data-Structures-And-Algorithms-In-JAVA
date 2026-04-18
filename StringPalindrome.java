/*String Palindrome  */



/*Here time complexity is O(n)  */
import java.util.Scanner;

public class StringPalindrome {

    public static boolean isStringPalindrome(String str) {
        for (int i = 0; i < (str.length()) / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string single word");
        String str = sc.next();
        System.out.println(isStringPalindrome(str));
        sc.close();

    }

}
