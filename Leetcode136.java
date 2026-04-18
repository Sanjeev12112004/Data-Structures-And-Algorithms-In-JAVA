
import java.util.Arrays;
import java.util.Scanner;

public class Leetcode136 {

    public static int SingleElement(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        for (i = 0; i < nums.length - 1; i++) {
            if (nums[i] != nums[i + 1]) {
                break;
            } else if (nums[i] == nums[i + 1]) {
                i += 1;
            }
        }

        return nums[i];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        int n = sc.nextInt();
        int nums[] = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int single = SingleElement(nums);
        System.out.println("Single value is" + single);

        sc.close();
    }

}
