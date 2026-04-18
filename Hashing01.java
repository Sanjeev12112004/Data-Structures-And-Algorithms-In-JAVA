/* HashMap creation creation and its operations */

import java.util.HashMap;

public class Hashing01 {

    public static void main(String[] args) {

        // taking eg of country-population
        HashMap<String, Integer> map = new HashMap<>();

        //(1) insertion using put(key,value)  function ->O(1)
        map.put("China", 150);
        map.put("India", 100);
        map.put("US", 50);

        System.out.println(map); // printing time no order like ascending , descending or sorting or priority , it totally ramdom koi bhi order hoga thats why hashmap are unordered

        //(2) get(key) function  ->O(1)
        int population = map.get("India");
        System.out.println(population);

        System.out.println(map.get("America"));// null dega agr agr vo key exist hi ni karta

        //(3) containsKey(key) function -> O(1) returns true if exist otherwise false if not exist
        System.out.println(map.containsKey("India"));
        System.out.println(map.containsKey("America"));

        //(4) remove(key) function -> (1) delete the key and its value from hashmap and returns deleted value
        System.out.println(map.remove("China"));
        System.out.println(map);

        //(5) size() return length of hashmap
        System.out.println(map.size());

        //(6) isEmpty() check emty hai ki ni
        System.out.println(map.isEmpty());

        //(7) clear() function , delete all items in hashmap
        map.clear();
        System.out.println(map);

    }

}
