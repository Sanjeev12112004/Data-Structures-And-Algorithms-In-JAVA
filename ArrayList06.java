/* Collections.sort(list) */

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList06 {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);
        list.add(7);
        list.add(3);
        System.out.println("Before sort:" + list);
        Collections.sort(list);
        System.out.println("After sort:" + list);
        Collections.sort(list, Collections.reverseOrder());// Sorting in descending order
        System.out.println(list);
    }

}
