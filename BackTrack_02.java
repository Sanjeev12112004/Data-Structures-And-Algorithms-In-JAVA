/* Question is that we have to find out all the substrings of a given string
 * Here also we use concept of BACKTRACKING
 * Backtracking is all about choices.
 * Jaha jada choices waha we use always backtrack.
 */

public class BackTrack_02 {

    public static void FindSubsets(String str, String ans, int i) {
        // base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            }
            System.out.println(ans);
            return;
        }

        // recursion
        //yes choice
        FindSubsets(str, ans + str.charAt(i), i + 1);

        // yha pe  yes yes yes hoteh hoteh base case pe aaya hoga fir backtrack laga hoga
        // uske baad ab no choice ko cover krega.........
        //No Choice
        FindSubsets(str, ans, i + 1);

    }

    public static void main(String[] args) {
        String str = "abcab";
        FindSubsets(str, "", 0);
    }

}
