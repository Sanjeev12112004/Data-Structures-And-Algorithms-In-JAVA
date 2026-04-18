/* Insertion in heaps */

import java.util.*;

public class Heaps_03 {

    static class Heap {

        static ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) {
            arr.add(data);

            int x = arr.size() - 1;
            int par = (x - 1) / 2;
            while (arr.get(x) < arr.get(par)) {
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);
                x = par;
                par = (x - 1) / 2;
            }

        }

        public int peek() {
            return arr.get(0);
        }

        public void Print() {
            System.out.println(arr);
        }
    }

    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(1);
        h.add(2);
        h.add(3);
        h.add(4);

        h.Print();

    }

}
