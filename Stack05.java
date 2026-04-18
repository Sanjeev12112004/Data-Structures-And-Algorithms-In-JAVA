/* Reverse a string using stack */

import java.util.Stack;

public class Stack05 {

    public static String Reverse(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder sb = new StringBuilder("");
        while (!s.isEmpty()) {
            sb.append(s.pop());
        }
        return sb.toString();

    }

    public static void main(String[] args) {
        String str = "SANJEEV";
        System.out.println("Reverse String will be: " + Reverse(str));

    }

}
