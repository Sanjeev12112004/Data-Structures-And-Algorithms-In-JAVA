/* LinkedHashSet  */

import java.util.LinkedHashSet;

public class Hashing11 {

    public static void main(String[] args) {
        LinkedHashSet<String> map = new LinkedHashSet<>();
        map.add("India");
        map.add("China");
        map.add("Nepal");
        map.add("Jammu");

        System.out.println(map);
        map.remove("China");
        System.out.println(map);
    }

}
