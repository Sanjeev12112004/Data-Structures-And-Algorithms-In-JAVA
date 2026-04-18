/* Delete from heap
 * concept of heapify-> method of restoring or maintianing heap property
 */

import java.util.ArrayList;

public class Heaps_04 {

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

        private void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i;

            if (left < arr.size() && arr.get(left) < arr.get(minIdx)) {
                minIdx = left;
            }
            if (right < arr.size() && arr.get(right) < arr.get(minIdx)) {
                minIdx = right;
            }
            if (minIdx != i) {
                // swap
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);
                heapify(minIdx); // niche ke node bhi sahi ho taki change dikat na aaye unmein
            }

        }

        public int remove() {
            int data = arr.get(0);

            //step 1
            int temp = arr.get(arr.size() - 1);
            arr.set(arr.size() - 1, arr.get(0));
            arr.set(0, temp);

            //step2
            arr.remove(arr.size() - 1);

            //call heapify
            heapify(0);
            return data;

        }

        public void Print() {
            System.out.println(arr);
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }

    }

    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);

        while (!h.isEmpty()) {
            System.out.println(h.peek());
            h.remove();
        }

    }

}
// agr h ki jagah pq likh de toh bhi same kaam hoga
// eska mtlb ye hua priorityqueue jcf mein bani hai is implimented using heap data structure