/* Same previous problem using string builder */

public class BackTrack_03 {

    public static void ChangeString(StringBuilder str, StringBuilder ans, int i) {
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            }
            System.out.println(ans);
            return;
        }

        //YES
        ChangeString(str, ans.append(str.charAt(i)), i + 1);

        // NO
        //ans.length()-1 esliye kyuki hm currrent ans ke latest add hua char ka delete ya undo kar rhe
        ChangeString(str, ans.deleteCharAt(ans.length() - 1), i + 1);// here basically backtrack happens
    }

    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("abc");
        StringBuilder ans = new StringBuilder("");
        ChangeString(str, ans, 0);

    }

}
