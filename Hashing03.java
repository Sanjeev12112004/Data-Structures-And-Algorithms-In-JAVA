/* Implementation of HashMap 
    eg., put() function  */

import java.util.*;

public class Hashing03 {

    static class HashMap<K, V> {// generic abhi key ka datatype fix nhi hai esliye angular braces mtlb general

        private class Node {

            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;//n
        // private int arr[];
        private int N;
        private LinkedList<Node> buckets[];// N

        @SuppressWarnings("unchecked") // faltu warnings ko ni aane dega kyuki hm bina linkedlist ka type bataye create kr rhw toh warning throw kr rha usse bacnhne ka liye we use Supress

        public HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }

        private int SearchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;
            for (int i = 0; i < ll.size(); i++) {
                Node node = ll.get(i);
                if (node.key == key) {
                    return di;
                }
                di++;
            }
            return -1;
        }

        @SuppressWarnings("unchecked")

        public void rehash() {
            LinkedList<Node> oldBuck[] = buckets;
            buckets = new LinkedList[N * 2];
            N = 2 * N;
            for (int i = 0; i < buckets.length; i++) {

                buckets[i] = new LinkedList<>();
            }

            // nodes -> add in bucket
            for (int i = 0; i < oldBuck.length; i++) {
                LinkedList<Node> ll = oldBuck[i];

                for (int j = 0; j < ll.size(); j++) {
                    Node node = ll.remove();
                    put(node.key, node.value);
                }
            }
        }

        // (1)  put()   O(lambda)
        public void put(K key, V value) {
            int bi = hashFunction(key);// between 0 to size-1

            int di = SearchInLL(key, bi); // valid idx or -1 

            if (di != -1) {
                Node node = buckets[bi].get(di);
                node.value = value;
            } else {
                buckets[bi].add(new Node(key, value));
                n++;
            }
            double lambda = n / N;
            if (lambda > 2.0) {
                rehash();
            }

        }
        // (2) containsKey()   O(1)

        public boolean conatainsKey(K key) {
            int bi = hashFunction(key);// between 0 to size-1

            int di = SearchInLL(key, bi); // valid idx or -1 

            if (di != -1) {
                return true;
            } else {
                return false;
            }
        }

        // (3) remove function  O(1)
        public V remove(K key) {
            int bi = hashFunction(key);// between 0 to size-1

            int di = SearchInLL(key, bi); // valid idx or -1 

            if (di != -1) {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            } else {
                return null;
            }

        }

        // (4) get() function  O(1)
        public V get(K key) {
            int bi = hashFunction(key);// between 0 to size-1

            int di = SearchInLL(key, bi); // valid idx or -1 

            if (di != -1) {
                Node node = buckets[bi].get(di);
                return node.value;
            } else {
                return null;
            }

        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for (int i = 0; i < buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];

                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        // isEmpty()
        public boolean isEmpty() {
            return n == 0;
        }

    }

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);

        }
        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
        System.out.println(hm.get("India"));

    }

}
