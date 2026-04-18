/*  Quick Sort */

public class DivideNConq2 {

    public static void quicksort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }

        // last element as pivot
        int pidx = Partition(arr, si, ei);// partition function to rearrange elements

        quicksort(arr, si, pidx - 1);//left
        quicksort(arr, pidx + 1, ei);//right
    }

    public static int Partition(int arr[], int si, int ei) {
        int pivot = arr[ei]; // pivot element
        int i = si - 1; // to make places of element that are lesser than pivot

        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        // swap pivot element with element at i+1
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, 9, 8, 2, 5};
        quicksort(arr, 0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
