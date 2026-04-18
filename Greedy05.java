
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* Indian Change using greedy technique */
public class Greedy05 {

    public static void main(String[] args) {
        Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        Arrays.sort(coins, Collections.reverseOrder());

        //Comparator.reverseOrder()  ye bhi likh saktehain
        int Count = 0;
        int amount = 590;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                while (coins[i] <= amount) {
                    Count++;
                    amount = amount - coins[i];
                    ans.add(coins[i]);
                }
            }
        }
        System.out.println("Total minm coins:" + Count);
        System.out.println(ans);

    }

}
