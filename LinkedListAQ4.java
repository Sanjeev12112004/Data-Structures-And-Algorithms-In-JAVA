
import java.util.LinkedList;

public class LinkedListAQ4 {

    public static LinkedList<Integer> Odd_Even(LinkedList<Integer> ll, LinkedList<Integer> list) {
        //  LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < ll.size(); i++) {
            if ((ll.get(i)) % 2 == 0) {
                list.add(ll.get(i));
            }
        }

        for (int j = 0; j < ll.size(); j++) {
            if (ll.get(j) % 2 != 0) {
                list.add(ll.get(j));
            }
        }
        return list;
    }

    public static void Print(LinkedList<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + "->");
        }
        System.out.println("null");

    }

    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addLast(8);
        ll.addLast(12);
        ll.addLast(10);
        ll.addLast(5);
        ll.addLast(4);
        ll.addLast(1);
        ll.addLast(6);
        Print(ll);
        LinkedList<Integer> list = new LinkedList<>();
        list = Odd_Even(ll, list);
        Print(list);
    }
}
