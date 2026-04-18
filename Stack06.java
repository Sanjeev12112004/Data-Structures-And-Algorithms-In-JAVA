/* Reverse a stack in T.C.=O(n) & S.C=O(1)  */
import java.util.Stack;

public class Stack06 {

    public static void BottomPush(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        BottomPush(s, data);
        s.push(top);
    }

    public static void Reverse(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }
        int top = s.pop();
        Reverse(s);
        BottomPush(s, top);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        Reverse(s);
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

}
