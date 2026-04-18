/* Iteration using Iterators */
import java.util.HashSet;
import java.util.Iterator;

public class Hashing09 {

    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Bangaluru");

        Iterator it = cities.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());// it.next() element ko get bhi kara dega aur auto update krbhi dega it iterator ko
        }
    }
}
