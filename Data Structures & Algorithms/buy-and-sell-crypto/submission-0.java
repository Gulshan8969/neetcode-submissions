class Solution {
    public int maxProfit(int[] prices) {
       int minPrice = Integer.MAX_VALUE;
    int maxProfit = 0;
    for (int price : prices) {
        minPrice = Math.min(minPrice, price);          // cheapest buy so far
        maxProfit = Math.max(maxProfit, price - minPrice); // sell today?
    }
    return maxProfit; 
    }
}
