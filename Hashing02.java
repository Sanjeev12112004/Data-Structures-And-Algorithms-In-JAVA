/* Iterations on HashMap */

import java.util.HashMap;
import java.util.Set;

public class Hashing02 {

    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("China", 150);
        map.put("India", 100);
        map.put("US", 50);

        Set<String> keys = map.keySet(); // set data structure to store keys , aage detail mein padhenge
        System.out.println(keys);

        // ab hm keys pe loop laga ke apna kaam kr sakte hain
        for (String k : keys) {// this for each loop already study in basics 
            System.out.println("Key=" + k + ",Value=" + map.get(k));
        }

        /*Note- eske alawa ham entrySet() function ka use kar sakte
        study by yourself  */

    }

}
