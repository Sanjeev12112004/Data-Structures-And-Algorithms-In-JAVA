
import java.util.Scanner;

public class InsertionSort {

    public static void InsertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int previous = i - 1;
            while (previous >= 0 && arr[previous] > current) {
                arr[previous + 1] = arr[previous];
                previous--;
            }
            arr[previous + 1] = current;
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
        InsertionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();

    }

}
