
/* check the arary sortd is or not  */
public class RecursionCheckSort {

    public static boolean IsSorted(int arr[], int i) {

        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return IsSorted(arr, i + 1);// recursive call
    }

    public static void main(String[] args) {
        int arr[] = {5, 6, 2};
        System.out.println(IsSorted(arr, 0));
    }
}
