class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;                                // one way to make 0: no coins

        for (int c : coins) {                     // one coin type at a time
            for (int a = c; a <= amount; a++) {   // forward: this coin can be reused
                dp[a] += dp[a - c];
            }
        }
        return dp[amount];
    }
}