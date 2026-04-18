/* First occurence of the element in the array */

public class RecursionFirstCheck {

    public static int FirstOccur(int arr[], int key, int i) {
        if (i == arr.length - 1) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return FirstOccur(arr, key, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = {8, 3, 6, 9, 5, 10, 2, 0, 5, 3};
        System.out.println(FirstOccur(arr, 100, 0));
    }
}
