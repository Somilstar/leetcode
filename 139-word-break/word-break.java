class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;                                 // empty prefix: always possible

        for (int i = 1; i <= n; i++) {
            for (String w : wordDict) {
                int len = w.length();
                // Can word w be the last piece of s[0..i-1]?
                if (len <= i && dp[i - len] && s.startsWith(w, i - len)) {
                    dp[i] = true;
                    break;                            // one way is enough
                }
            }
        }
        return dp[n];
    }
}