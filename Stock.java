
public class Stock {

    public static int CalcProfit(int prices[]) {// prices is noting but selling price

        int bp = Integer.MAX_VALUE;
        int maxp = 0;
        for (int i = 0; i < prices.length; i++) {
            if (bp < prices[i]) {
                int profit = prices[i] - bp;// todays profit
                maxp = Math.max(maxp, profit);
            } else {
                bp = prices[i];
            }
        }
        return maxp;
    }

    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit is " + CalcProfit(prices));
    }
}
