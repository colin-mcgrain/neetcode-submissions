class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int l = 0;
        int r = 1;
        int profit;
        while (r < prices.length) {
            if (prices[r] > prices[l]) {
                profit = prices[r] - prices[l];
                if (profit > max) {
                    max = profit;
                }
            } else {
                l = r;
            }
            r++;

        }
        return max;
    }
}
