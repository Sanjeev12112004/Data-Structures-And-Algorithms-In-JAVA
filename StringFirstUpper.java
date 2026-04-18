
public class StringFirstUpper {

    public static String toUpperCase(String str) {
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < (str.length() - 1)) {// check if space is not at the end of the string
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }

        }
         return sb.toString();
        //System.out.println(sb);

    }

    public static void main(String[] args) {
        String str = "hello world";
        System.out.println(toUpperCase(str));
        //toUpperCase(str);
    }
}/* here time complexity is O(n) and space complexity is O(n) */
