/*Stock Span Problem */

import java.util.*;

public class Stack07 {

    public static void StockSpan(int stock[], int span[]) {
        Stack<Integer> s = new Stack<>();
        span[0] = 1;// For the first day, the span is 1
        s.push(0);

        for (int i = 1; i < stock.length; i++) {
            int curr_Pr = stock[i];
            while (!s.isEmpty() && stock[s.peek()] <= curr_Pr) {
                s.pop();
            }
            if (s.isEmpty()) {
                span[i] = i + 1;// If the stack is empty, the span is i+1
            } else {
                int prev_High = s.peek();
                span[i] = i - prev_High;// If the stack is not empty, the span
            }
            s.push(i);
        }
    }

    public static void main(String[] args) {
        int stock[] = {100, 80, 60, 70, 60, 85, 100};// Stock prices
        int span[] = new int[stock.length];
        StockSpan(stock, span);
        for (int i = 0; i < span.length; i++) {
            System.out.print(span[i] + " ");
        }
    }

}
