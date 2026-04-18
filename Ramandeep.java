
// import java.util.*;
// class Ramandeeep {
//     public static String Reverse(String str) {
//         Stack<Character> s = new Stack<>();
//         int idx = 0;
//         while (idx < str.length()) {
//             s.push(str.charAt(idx));
//             idx++;
//         }
//         StringBuilder sb = new StringBuilder("");
//         while (!s.isEmpty()) {
//             sb.append(s.pop());
//         }
//         return sb.toString();
//     }
//     public static void main(String[] args) {
//         String str = "SANJEEV";
//         System.out.println("Reverse String will be: " + Reverse(str));
//     }
// }
// import java.util.ArrayList;
// public class Ramandeep {
//     public static int Calc(int n) {
//         int n1 = n, sum = 0;
//         while (n1 != 0) {
//             int l = n1 % 10;
//             sum = sum + (int) Math.pow(l, 2);
//             n1 = n1 / 10;
//         }
//         return sum;
//     }
//     public static boolean Happy(int num) {
//         ArrayList<Integer> list = new ArrayList<>();
//         int check = num;
//         list.add(check);
//         while (true) {
//             check = Calc(check);
//             list.add(check);
//             if (check == 1) {
//                 return true;
//             }
//             if (list.contains(check)) {
//                 return false;
//             }
//         }
//     }
//     public static void main(String[] args) {
//         int num = 19;
//         System.out.println(Happy(num));
//     }
// }
// public class Ramandeep {

//     public static int check(int arr[]) {
       

//     }

//     public static void main(String[] args) {
//         int arr[] = {3, 2, 1, 5};
//         System.out.println(Check(arr));
//     }
// }
