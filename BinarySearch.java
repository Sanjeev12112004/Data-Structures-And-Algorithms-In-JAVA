/*Binary Search Algorithm Technique */

import java.util.*;

public class BinarySearch {

    public static int binarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length - 1;// initialise start and end
        while (start <= end) {
            int mid = (start + end) / 2;

            //comparisons
            if (numbers[mid] == key)// found key
            {
                return mid;
            }
            if (numbers[mid] < key)//right case (second half)
            {
                start = mid + 1;
            } else // left case(first half)
            {
                end = mid - 1;
            }
        }
        return -1;// Not Found condn
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l, key, result;
        System.out.println("Enter length");
        l = sc.nextInt();
        int numbers[] = new int[l];
        System.out.println("Enter " + l + " numbers in sorted form in increasing order ");
        for (int j = 0; j < l; j++) {
            numbers[j] = sc.nextInt();
        }
        System.out.println("Enter key u want to search");
        key = sc.nextInt();
        result = binarySearch(numbers, key);
        if (result == -1) {
            System.out.println("Key not present");
        } else {
            System.out.println("Found at index " + result);
        }
        sc.close();
    }
}
