class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length - 1; i++) {
            int maxSellingPrice = 0;
            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] > prices[i]) {
                    maxSellingPrice = Math.max(maxSellingPrice, prices[j]);
                }
            }
            maxProfit = Math.max(maxProfit, maxSellingPrice - prices[i]);
        }
        return maxProfit;
}
}
