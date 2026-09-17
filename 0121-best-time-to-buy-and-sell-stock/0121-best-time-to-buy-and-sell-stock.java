class Solution {
    public int maxProfit(int[] arr) {
        int buyingPrice = arr[0];
        int profit = 0;
        for (int i = 1; i < arr.length; i++) {
            buyingPrice = Math.min(buyingPrice, arr[i]);
            int currentProfit = arr[i] - buyingPrice;
            profit = Math.max(currentProfit, profit);

        }

        return profit;
    }
}