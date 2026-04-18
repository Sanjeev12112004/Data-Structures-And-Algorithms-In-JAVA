// ArrayList Operations

import java.util.ArrayList;

public class ArrayList01 {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //add
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        // get
        int a = list.get(0);
        int b = list.get(3);
        System.out.println(a + " " + b);

        // delete
        list.remove(1);
        System.out.println(list);
        list.remove(2);
        System.out.println(list);

        //set element at given index
        list.set(2, 10);//set 10 at index 2
        System.out.println(list);

        // contains
        boolean c = list.contains(1);
        System.out.println(c);
        boolean d = list.contains(12);
        System.out.println(d);
    }

}
