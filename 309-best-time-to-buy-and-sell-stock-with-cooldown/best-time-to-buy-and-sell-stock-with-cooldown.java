class Solution {
    public int maxProfit(int[] prices) {
        int hold = -prices[0];   // best profit while holding a stock
        int sold = 0;            // best profit if we sold today
        int rest = 0;            // best profit while free to buy

        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];

            // Compute all three from YESTERDAY's values
            int newHold = Math.max(hold, rest - p);   // keep holding, or buy today
            int newSold = hold + p;                   // sell today
            int newRest = Math.max(rest, sold);       // keep resting, or finish a cooldown

            hold = newHold;
            sold = newSold;
            rest = newRest;
        }
        return Math.max(sold, rest);
    }
}