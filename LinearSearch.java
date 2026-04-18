// Linaer Search

import java.util.*;

public class LinearSearch {

    public static int LinearSearch(int numbers[], int key) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l, key;
        System.out.println("Enter length");
        l = sc.nextInt();
        int numbers[] = new int[l];
        System.out.println("Enter " + l + " numbers: ");
        for (int j = 0; j < l; j++) {
            numbers[j] = sc.nextInt();
        }
        System.out.println("Enter key u want to search");
        key = sc.nextInt();
        int index = LinearSearch(numbers, key);
        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at index : " + index);
        }
        sc.close();
    }
}
