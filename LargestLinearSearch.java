/*Finding largest item in array through Linear Search Algorithm */

import java.util.*;

public class LargestLinearSearch {

    public static int LargestLinearSearch(int arr[]) {
        int largest = Integer.MIN_VALUE;// Initialization largest to negative infinitive
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of array: ");
        int l = sc.nextInt();
        int arr[] = new int[l];
        System.out.println("Enter " + l + " elements");
        for (int j = 0; j < l; j++) {
            arr[j] = sc.nextInt();
        }
        int max = LargestLinearSearch(arr);
        System.out.println("Highest element is:" + max);
        sc.close();

    }
}
