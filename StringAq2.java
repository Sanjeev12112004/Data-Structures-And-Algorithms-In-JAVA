/*Determine if 2 Strings are  anagrams of each other.
 * What are anagrams?
 * Anagrams are words or phrases formed by rearranging the letters of another word or phrase.
 *  All original letters must be used exactly once.
 * eg care race  
 */
import java.util.Scanner;

public class StringAq2 {

    public static int Timer(String s, char ch) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                count++;
            }
        }
        return count;
    }

    public static boolean CheckAnagrams(String str1, String str2) {
        if (str1.length() == str2.length()) {
            for (int i = 0; i < str1.length(); i++) {
                char ch = str1.charAt(i);
                int count1 = Timer(str1, ch);
                int count2 = Timer(str2, ch);
                if (count1 != count2) {
                    return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string: ");
        String str1 = sc.next();
        System.out.println("Enter second string: ");
        String str2 = sc.next();
        System.out.println(CheckAnagrams(str1.toLowerCase(), str2.toLowerCase()));
        sc.close();
    }
}
