/* Monotonic Arraylist */
import java.util.ArrayList;

public class ArrayListAQ1 {

    public static boolean CheckMonotonic(ArrayList<Integer> list) {
        boolean a = true;
        boolean d = true;
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                a = false;
            }
            if (list.get(i) < list.get(i + 1)) {
                d = false;
            }
        }
        return a || d;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);

        if (CheckMonotonic(list)) {
            System.out.println("The list is monotonic");
        } else {
            System.out.println("The list is not monotonic");
        }
    }

}
