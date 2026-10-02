class Solution {
    public int buyChoco(int[] prices, int money) {
        int min = Integer.MAX_VALUE;
        int secondMin = min;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] <= min) {
                secondMin = min;
                min = prices[i];
            } else if (prices[i] < secondMin && prices[i] > min) {
                secondMin = prices[i];
            }
        }

        if (money < (min + secondMin)) {
            return money;
        } else {
            return money - (min + secondMin);
        }
    }
}