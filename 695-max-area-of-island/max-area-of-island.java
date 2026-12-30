class Solution {

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, r, c));
                }
            }
        }
        return maxArea;
    }

    // Sinks the island containing (r, c) and returns its area
    private int dfs(int[][] grid, int r, int c) {
        // Outside the grid, water, or already visited: adds nothing
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return 0;
        if (grid[r][c] != 1) return 0;

        grid[r][c] = 0;                 // mark visited

        return 1                        // this cell
             + dfs(grid, r + 1, c)      // down
             + dfs(grid, r - 1, c)      // up
             + dfs(grid, r, c + 1)      // right
             + dfs(grid, r, c - 1);     // left
    }
}