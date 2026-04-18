
public class StringSubstring {

    public static void SubString(String str, int start, int end) {
        String substr = "";
        for (int i = start; i < end; i++) {
            substr += str.charAt(i);
        }
        System.out.println(substr);
    }

    public static void main(String[] args) {
        String S = "HelloWorld";
        SubString(S, 0, 5);
        System.out.println(S.substring(0, 5));

    }
}
/*In java instead of doing all this thing we hava a method called substring() which can be used to get the substring of a string.*/
/*Thats why two egs taken to understood properly
 */