/* Pair sum 1 using two pointers approach */

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList11 {

    public static boolean pairsum1(ArrayList<Integer> list, int target) {
        int lp = 0;
        int rp = list.size() - 1;
        while (lp < rp) {
            if ((list.get(lp) + list.get(rp)) == target) {
                return true;
            } else if ((list.get(lp) + list.get(rp)) < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n;
        System.out.println("Enter number of elements you wnat to add in the list");
        n = sc.nextInt();
        System.out.println("Enter" + n + " elements in the list");
        for (int i = 0; i < n; i++) {
            list.add(i, sc.nextInt());

        }
        int target = 5;// target sum
        System.out.println(pairsum1(list, target));
        sc.close();

    }

}
