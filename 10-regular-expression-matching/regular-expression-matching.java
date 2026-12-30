class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;

        // An empty s can match patterns like a*, a*b*, .*c*
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);

                if (pc == '*') {
                    char x = p.charAt(j - 2);                    // the character before *
                    dp[i][j] = dp[i][j - 2]                      // zero copies of x
                            || (matches(s.charAt(i - 1), x)      // or: one more copy of x
                                && dp[i - 1][j]);
                } else {
                    dp[i][j] = matches(s.charAt(i - 1), pc)      // normal character or '.'
                            && dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    private boolean matches(char c, char pc) {
        return pc == '.' || pc == c;
    }
}