
import java.util.Arrays;
import java.util.Comparator;

/* fractional Knapsack */
public class Greedy02 {

    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int wt[] = {10, 20, 30};

        int w = 50;// knapsack weight

        double ratio[][] = new double[val.length][2];
        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i] / (double) wt[i];
        }

        // sort in ascending
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
        int capacity = w;
        int finalValue = 0;
        for (int i = ratio.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][0];

            if (capacity >= wt[idx]) {// include full item
                finalValue = finalValue + val[idx];
                capacity = capacity - wt[idx];
            } else {
                // nclude fractional items

                finalValue += (ratio[i][1] * capacity);
                capacity = 0;
                break;
            }
        }
        System.out.println("MAXIMUM PROFIT " + finalValue);
    }
}
