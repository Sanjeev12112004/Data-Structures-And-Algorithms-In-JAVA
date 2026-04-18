
import java.util.Scanner;

public class PrintSubArrays {
 
    public static void PrintSubArrays(int arr[]) {
        int TSA = 0;
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                for (int k = start; k <= end; k++) {
                    System.out.print(arr[k] + " ");
                }
                TSA++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total SubArrays: " + TSA);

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
        PrintSubArrays(arr);
        sc.close();

    }
}
