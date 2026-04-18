/*This is all about inbuilt sort for competitive coding in which complexity is T.C.= nlogn
 * far better than bubble sort and selection sort and inseertion sort
 */

import java.util.Arrays;
import java.util.Scanner;

public class InbuiltSort {

    public static void Print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l;
        System.out.println("Enter the length of array:");
        l = sc.nextInt();
        int arr[] = new int[l];
        System.out.println("Enter " + l + " elements:");
        for (int i = 0; i < l; i++) {
            arr[i] = sc.nextInt();
        }
        //Arrays.sort(arr);
        Arrays.sort(arr, 0, 3);// sort first 3 elements means from index 0 to 2 i.e, 
        // element of index 3 is excluded

        Print(arr);
        sc.close();
    }
}
