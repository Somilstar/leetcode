class Solution {
    private int[] memo;

    public int climbStairs(int n) {
        memo = new int[n + 1];
        return ways(n);
    }

    private int ways(int n) {
        if (n <= 2) return n;
        if (memo[n] != 0) return memo[n];           // already computed

        memo[n] = ways(n - 1) + ways(n - 2);        // compute once and save
        return memo[n];
    }
}