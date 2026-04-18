/* Queue using java collections framework
 * 
 * 
 * here also we are using the Queue interface which is present in java collections framework
 * all operatons performed in O(1) time complexity
 */

//import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.Queue;

public class Queue04 {

    public static void main(String[] args) {
        // Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new ArrayDeque<>();

        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);

        // System.out.println();
        // System.out.println();
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }

}
