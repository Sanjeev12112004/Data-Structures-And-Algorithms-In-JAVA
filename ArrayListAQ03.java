/* most frequent number */
import java.util.ArrayList;

public class ArrayListAQ03 {

    public static int Calc_Count(ArrayList<Integer> list, int data, int index) {
        int count = 0;
        for (int i = index; i < list.size(); i++) {
            if (list.get(i) == data) {
                count++;
            }
        }
        return count;
    }

    public static int Frequent(ArrayList<Integer> list, int key) {
        int index = 0;
        int maxcount = 0;
        int majority = Integer.MIN_VALUE;
        //int maxCount=0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == key) {
                index = i;
                break;

            }
        }
        for (int j = index + 1; j < list.size(); j++) {
            int num = list.get(j);
            if (list.get(j) == majority) {
                continue;
            }
            int crnt_Count = Calc_Count(list, num, (index + 1));
            maxcount = Math.max(crnt_Count, maxcount);
            majority = num;

        }
        return majority;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(2);
        list.add(2);
        list.add(2);
        list.add(3);
        int key = 2;
        System.out.println(Frequent(list, key));
    }

}
