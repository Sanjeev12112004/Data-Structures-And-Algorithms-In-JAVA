
import java.util.*;

public class countingSort {

    public static void CountSort(int arr[]) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        int count[] = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l;
        System.out.println("Enter the length");
        l = sc.nextInt();
        int arr[] = new int[l];
        System.out.println("Enter the elements");
        for (int i = 0; i < l; i++) {
            arr[i] = sc.nextInt();
        }
        CountSort(arr);
        System.out.println("Sorted array");
        for (int i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");

        }
    }
}
