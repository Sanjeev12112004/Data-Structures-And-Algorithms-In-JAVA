/* Divide And Conquer . In this code we understand about merge sort */

public class DivideNConq {

    public static void mergesort(int arr[], int si, int ei) {
        if (si == ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergesort(arr, si, mid);// left half
        mergesort(arr, mid + 1, ei);// right half

        merge(arr, si, mid, ei);// merge the two halves
    }

    public static void merge(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si, j = mid + 1, k = 0;

        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];// left half element is smaller
                i++;
            } else {
                temp[k] = arr[j];// right half element is smaller
                j++;
            }
            k++;
        }
        // copy remaining elements of left, if there are any
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        //copy remainning elements of right ,if there are any
        while (j <= ei) {
            temp[k++] = arr[j++];
        }
        // copy to original array
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];// copy back to original array
        }
    }

    public static void main(String[] args) {
        int arr[] = {6};
        mergesort(arr, 0, arr.length - 1);

        System.out.println("After sorting elements:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
