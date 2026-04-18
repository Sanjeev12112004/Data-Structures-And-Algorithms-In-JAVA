
import java.util.*;

public class ReverseArray {

    public static void ReverseArray(int arr[]) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
    }

    public static void ReverseUsingAnotherArray(int arr[]) {
        int a = arr.length - 1;
        int arr1[] = new int[a + 1];
        for (int i = 0; i < arr.length; i++) {
            arr1[i] = arr[a];
            a--;

        }
        System.out.println("After reversing the array:");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");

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
        ReverseUsingAnotherArray(arr);// esme time aur space complexity dono n hai

        //ReverseArray(arr);//time toh n hi hoga but space complexity become constant
        // System.out.println("After reversing the array:");
        // for (int i = 0; i < l; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        sc.close();
    }
}
