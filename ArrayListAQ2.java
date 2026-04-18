/* leetcode mein only 60 cases passed not submitted */
import java.util.ArrayList;

public class ArrayListAQ2 {

    public static boolean Search_NOT_Present(ArrayList<Integer> list, int target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == target) {
                return false;
            }
        }
        return true;
    }

    public static boolean Alone(ArrayList<Integer> list, ArrayList<Integer> list2, int num) {
        int idx = 0;
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == num) {
                count++;
                idx = i;
            }
        }
        if (count == 1
                && (Search_NOT_Present(list, list.get(idx) + 1) && Search_NOT_Present(list, list.get(idx) - 1))) {
            list2.add(list.get(idx));
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        list1.add(1);
        list1.add(3);
        list1.add(5);
        list1.add(3);
        for (int i = 0; i < list1.size(); i++) {
            if (Alone(list1, list2, list1.get(i))) {
                System.out.println(list1.get(i) + " is added");
            }
        }
        System.out.println("Alone list will be: " + list2);
    }
}
