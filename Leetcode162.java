/*  Finding the peak element of the array */

public class Leetcode162 {

    public static int Peak(int arr[]) {
        int n = arr.length;

        if (n == 1) {
            return 0;
        }

        if (arr[0] > arr[1]) {
            return 0;
        }
        if (arr[n - 1] > arr[n - 2]) {
            return n - 1;
        }

        int lp = 1;
        int rp = arr.length - 2;
        while (lp <= rp) {

            if (arr[rp - 1] < arr[rp] && arr[rp] > arr[rp + 1]) {
                return rp;
            } else if (arr[lp - 1] < arr[lp] && arr[lp] > arr[lp + 1]) {
                return lp;
            }
            lp++;
            rp--;
        }
        return 0;

    }

    public static void main(String[] args) {
        int arr[] = {3, 2, 1};
        System.out.println("Index of Peak element is " + Peak(arr));
    }

}
