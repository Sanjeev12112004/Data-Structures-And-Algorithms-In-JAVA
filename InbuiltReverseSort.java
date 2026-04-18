/*Inbuilt sorting for descending order */
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class InbuiltReverseSort {

    public static void Print(Integer arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer arr[] = {1, -6, 0, 9, 2, -3};

        Arrays.sort(arr, Collections.reverseOrder());// Inbuilt sorting for descending order
        Print(arr);

    }
}
