package interviewprep.blindleetcode75qna.section2array;

import java.util.Arrays;

public class S2_BestTimeToBuyAndSellStock {

    public static void main(String[] args) {
        S2_BestTimeToBuyAndSellStock s2Obj = new S2_BestTimeToBuyAndSellStock();
        //int[] prices = {7,1,5,3,6,4};
        int[] prices = {7,6,4,3,1};
        s2Obj.mySolution(prices);
        s2Obj.blindMaxProfit(prices);
    }

    private void mySolution(int[] prices) {

    }

    private int blindMaxProfit(int[] prices) {
        System.out.println("Prices: ");
        Arrays.stream(prices).forEach(System.out::println);
        int profit = 0,
            left = 0;
        for (int right=1; right<prices.length; right++) {
            if (prices[right] > prices[left]) {
                profit = Math.max(profit, prices[right] - prices[left]);
            } else {
                left = right;
            }
        }
        System.out.println("Profit: " + profit);
        return profit;
    }

}
