class Solution {

    public int numIslands(char[][] grid) {
        int count = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    count++;              // found a new island
                    sink(grid, r, c);     // erase the whole island
                }
            }
        }
        return count;
    }

    // Turn this cell and every land cell connected to it into water
    private void sink(char[][] grid, int r, int c) {
        // Stop: outside the grid, or water (or already sunk)
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (grid[r][c] != '1') return;

        grid[r][c] = '0';                 // mark visited

        sink(grid, r + 1, c);             // down
        sink(grid, r - 1, c);             // up
        sink(grid, r, c + 1);             // right
        sink(grid, r, c - 1);             // left
    }
}