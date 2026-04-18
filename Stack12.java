/* Maximum area in histogram */
import java.util.Stack;

public class Stack12 {

    public static int maxArea(int[] arr) {

        int max_Area = 0;
        int nsl[] = new int[arr.length];
        int nsr[] = new int[arr.length];

        //Next Smaller right
        Stack<Integer> s = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[i] <= arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsr[i] = arr.length;
            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }
        s = new Stack<>();//clear the stack
        //Next Smaller left
        for (int i = 0; i < arr.length; i++) {
            while (!s.isEmpty() && arr[i] <= arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        //Area calculation
        for (int i = 0; i < arr.length; i++) {
            int h = arr[i];
            int w = nsr[i] - nsl[i] - 1;
            int currArea = h * w;
            max_Area = Math.max(max_Area, currArea);
        }
        return max_Area;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4};
        System.out.println("Maximum area is " + maxArea(arr));
    }
}
