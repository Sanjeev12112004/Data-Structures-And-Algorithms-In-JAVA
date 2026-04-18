/*Smallest element using linear search algorithm */

import java.util.Scanner;

public class SmallestLinearSearch {

    public static int Smallest(int arr[]) {
        int smallest = Integer.MAX_VALUE;// initialise with plus infinity
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        return smallest;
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
        int min = Smallest(arr);
        System.out.println("Smallest element is:" + min);
        sc.close();
    }
}
