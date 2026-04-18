/* Deque -------> Double ended queue  always using jcf */
import java.util.*;

public class Queue10 {

    public static void main(String[] args) {
        Deque<Integer> deque = new LinkedList<>();
        deque.add(10);
        deque.add(20);
        deque.addFirst(30);
        deque.addLast(40);
        System.out.println(deque);
        // deque.remove();
        // System.out.println(deque);
        // deque.removeFirst();
        // System.out.println(deque);
        // deque.removeLast();
        // System.out.println(deque);

        System.out.println("First element: " + deque.getFirst());
        System.out.println("Last element: " + deque.getLast());
        System.out.println(deque.isEmpty());

    }
}
