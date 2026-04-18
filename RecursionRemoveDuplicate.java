/* Remove duplicate characters from a given string */

public class RecursionRemoveDuplicate {

    public static void removeDuplicate(String str, int idx, StringBuilder newStr, boolean map[]) {
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        // kaam
        char currChar = str.charAt(idx);
        if (map[currChar - 'a'] == true) {

            // dublicate
            removeDuplicate(str, idx + 1, newStr, map);

        } else {
            map[currChar - 'a'] = true;
            removeDuplicate(str, idx + 1, newStr.append(currChar), map);
        }
    }

    public static String RemoveD(String str, boolean map[], StringBuilder sb) {
        for (int i = 0; i < str.length(); i++) {
            if (map[str.charAt(i) - 'a'] == true) {
                continue;
            } else {
                sb.append(str.charAt(i));
                map[str.charAt(i) - 'a'] = true;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "appnnacollege";
        boolean[] map = new boolean[26];
        removeDuplicate(str, 0, new StringBuilder(""), map);

        // without recursion
        System.out.println();
        str = "appnnacollege";
        boolean[] map2 = new boolean[26];
        System.out.println(RemoveD(str, map2, new StringBuilder("")));
    }

}
