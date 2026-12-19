class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int minPrice = prices[0];
        int r = 1;
        while(r < prices.length) {
            minPrice = (prices[r] < minPrice) ? prices[r] : minPrice;
            int profit = prices[r] - minPrice;
            maxProfit = (profit > maxProfit) ? profit : maxProfit;
            r++;
        }
        return maxProfit;
    }
}
