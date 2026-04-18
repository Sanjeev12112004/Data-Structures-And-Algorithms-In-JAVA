/*  LinkedHashMap same as HashMap but only differnece is that
it is ordered based on insertion order*/

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Hashing04 {

    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 150);
        lhm.put("China", 200);
        lhm.put("US", 40);
        lhm.put("Nepal", 30);

        System.out.println(lhm);

        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 150);
        hm.put("China", 200);
        hm.put("US", 40);
        hm.put("Nepal", 30);

        System.out.println(hm);

    }

}
