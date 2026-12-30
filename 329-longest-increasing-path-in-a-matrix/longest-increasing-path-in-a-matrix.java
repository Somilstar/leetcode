class Solution {

    private int[][] memo;
    private int[][] matrix;
    private int rows, cols;
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        this.matrix = matrix;
        rows = matrix.length;
        cols = matrix[0].length;
        memo = new int[rows][cols];           // 0 means "not computed yet"

        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, dfs(r, c));
            }
        }
        return best;
    }

    // Longest increasing path starting at (r, c)
    private int dfs(int r, int c) {
        if (memo[r][c] != 0) return memo[r][c];    // already computed

        int longest = 1;                            // the path containing just this cell
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols
                    && matrix[nr][nc] > matrix[r][c]) {      // must go strictly up
                longest = Math.max(longest, 1 + dfs(nr, nc));
            }
        }

        memo[r][c] = longest;
        return longest;
    }
}