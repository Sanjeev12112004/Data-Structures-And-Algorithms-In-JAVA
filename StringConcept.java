/*Undertstanding of various concepts related to String */

public class StringConcept {

    public static void main(String[] args) {
        // Creating a StringBuilder object
        StringBuilder sb = new StringBuilder("");/*sb ek object hai joki toString fn sa string me convert hoga */
        //System.out.println(sb.toString());
        for (char ch = 'a'; ch <= 'z'; ch++) {
            sb.append(ch);// string ke piche jodne keliye append fn
        }
        System.out.println(sb.toString());
        //T.C=O(26)
        // agar koi length ki String hoti toh sb.append(str) fn use karega aur T.C=O(n2)
        System.out.println(sb.length());
    }
}
