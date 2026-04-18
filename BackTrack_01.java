/* Here we understand about how backtracking works in array */
public class BackTrack_01 {

    public static void ChangeArray(int arr[], int i, int v) {
        // base case
        if (i == arr.length) {
            PrintArr(arr);
            return;
        }

        // recursion or kaam
        arr[i] = v;
        ChangeArray(arr, i + 1, v + 1);
        arr[i] = arr[i] - 2;   // yahi backtrack stmt implement kar raha hai.....

    }

    public static void PrintArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = new int[6];
        ChangeArray(arr, 0, 1);
        PrintArr(arr);
    }

}
