/* Push at the bottom of the stack using recursion */
import java.util.Stack;

public class Stack04 {

    public static void Bottom_Push(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        Bottom_Push(s, data);
        s.push(top);

    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        Bottom_Push(s, 4);
        System.out.println(s);
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
        // System.out.println(s);
    }
}
