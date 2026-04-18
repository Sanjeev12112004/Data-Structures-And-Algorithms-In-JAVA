
/* Iterattion using enhanced for loop-----> for each loop */
import java.util.HashSet;

public class Hashing10 {

    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("India");
        set.add("Nepal");
        set.add("Us");
        set.add("China");
        System.out.println(set);

        for (String s : set) {
            System.out.println(s);
        }
    }

}
