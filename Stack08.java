/*  NextGreater using iteration */

public class Stack08 {

    public static int helper(int arr[], int i) {
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] > arr[i]) {
                return arr[j];

            }
        }
        return -1;

    }

    public static void NextGreater(int arr[]) {
        int nxtG[] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            nxtG[i] = helper(arr, i);
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(nxtG[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 8, 0, 1, 3};
        NextGreater(arr);
    }

}
