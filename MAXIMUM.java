/* maximum element from 2d array that repeats atleast twice */

import java.util.ArrayList;
import java.util.Collections;

public class MAXIMUM {

    public static int Count(int arr[][], int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int MaxElement(int arr[][], int k) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                int n = Count(arr, arr[i][j]);
                if (n >= k) {
                    list.add(arr[i][j]);
                }
            }
        }
        Collections.sort(list);
        if (list.isEmpty()) {
            return -1;
        }
        return list.get(list.size() - 1);

    }

    public static void main(String[] args) {
        int arr[][] = {{1, 4}, {12, 45}, {3, 8}, {10, 12}};
        int k = 3;
        int max = MaxElement(arr, k);
        System.out.println("Maximum is " + max);
    }
}
