
public class StringCompression {

    public static String Compression(String str) {
        String ch = "";
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;// as a counter to count the number of times a character is repeated aur strng bhi banega
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            ch += str.charAt(i);// storing the character in ch
            if (count > 1) {
                ch += count.toString();
            }

        }
        return ch;
    }

    public static String CompressionBuilder(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;// as a counter to count the number of times a character is repeated aur strng bhi banega
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if (count > 1) {
                sb.append(count.toString());
            }

        }
        return sb.toString();

    }

    public static void main(String[] args) {
        System.out.println(CompressionBuilder("aaabbbccc")); // a3b3c3
    }
}
/*T.C=O(n) as trverase the string of its length*/
