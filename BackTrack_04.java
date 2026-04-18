/* The question is all about finding the all permutations of given string */
public class BackTrack_04 {

    public static void Permutation(String str, String ans) {
        //base case
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        //recursion
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);

            //"abcde" => "ab"+"de" = "abde" agar c ko remove krna hoga, aise krenge kyuki string immutable hota hai
            String Nstr = str.substring(0, i) + str.substring(i + 1, str.length());
            Permutation(Nstr, ans + current);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        Permutation(str, "");
    }
}
