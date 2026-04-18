/* Subarray sum equal to k */
import java.util.*;

public class Hashing17 {

    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int nums[] = {10, 2, -2, -20, 10};
        int k = -10;
        map.put(0, 1); // agr kisi ka sum 0 hua jo hm track kr rhw ho

        int ans = 0;
        int sum = 0;

        for (int j = 0; j < nums.length; j++) {
            sum += nums[j];// sum(j)
            if (map.containsKey(sum - k)) {
                ans += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Number of subarrays: " + ans);
    }
}
