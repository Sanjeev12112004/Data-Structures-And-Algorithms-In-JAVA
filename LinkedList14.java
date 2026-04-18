/*  Study about LinkedList in java collections framework */

import java.util.LinkedList; // import java.util.*;

public class LinkedList14 {

    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();// create a linked list of integers
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);

        System.out.println(ll);

        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);
        ll.add(0, 2);
        System.out.println(ll);
        System.out.println(ll.size());
        //System.out.println(ll.contains(2)) ;
        System.out.println(ll.get(0));
        ll.remove(0);
        System.out.println(ll);

        boolean flag = ll.contains(5);
        System.out.println(flag);



        // works every functions of Arraylist same as in LinkedList

    }

}
