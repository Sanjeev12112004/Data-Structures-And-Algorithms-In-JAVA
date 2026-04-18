
import java.util.ArrayList;

public class ArrayList08 {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            list1.add(i);
            list2.add(2 * i);
            list3.add(3 * i);
        }
        list.add(list1);
        list.add(list2);
        list.add(list3);
        list2.remove(3);
        list2.remove(2);

        for (int i = 0; i < list.size(); i++) {
            ArrayList<Integer> curr = list.get(i);
            for (int j = 0; j < curr.size(); j++) {
                System.out.print(curr.get(j) + " ");
            }
            System.out.println();
        }
        System.out.println(list);
    }

}
