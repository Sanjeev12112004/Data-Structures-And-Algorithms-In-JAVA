/* Union And InterSection */

import java.util.ArrayList;
import java.util.HashSet;

public class Hashing14 {

    public static void main(String[] args) {
        int arr1[] = {7, 3, 9};
        int arr2[] = {6, 3, 9, 2, 9, 4};
        ArrayList<Integer> arr = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int j = 0; j < arr2.length; j++) {
            set.add(arr2[j]);
        }
        System.out.println("Union " + set.size());

        for (Integer s : set) {
            arr.add(s);

        }
        System.out.println(arr);
        System.out.println();

        set.clear();
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        int count = 0;
        arr = new ArrayList<>();
        for (int j = 0; j < arr2.length; j++) {
            if (set.contains(arr2[j])) {
                count++;
                arr.add(arr2[j]);
                set.remove(arr2[j]);

            }
        }
        System.out.println("Intersection " + count);
        System.out.println(arr);

    }
}
