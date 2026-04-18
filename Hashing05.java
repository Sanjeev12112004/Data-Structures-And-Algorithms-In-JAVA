/*  TreeMap - same as HashMap and LinkedHashMap
but here only difference is that keys are sorted and rest same.
all operations are also same but with O(logn) time complexity */

import java.util.TreeMap;

public class Hashing05 {

    public static void main(String[] args) {
        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("India", 200);
        tm.put("China", 100);
        tm.put("US", 50);
        tm.put("Indonesia", 25);
        tm.put("Nepal", 10);

        System.out.println(tm); //yaha sorting string mein hua toh vo alphabet mtlb ASCII lelega
    }

}
