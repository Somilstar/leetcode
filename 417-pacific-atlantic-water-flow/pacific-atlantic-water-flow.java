class Solution {

    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private int rows, cols;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        rows = heights.length;
        cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Start from every cell that touches each ocean
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific);            // top row → Pacific
            dfs(heights, rows - 1, c, atlantic);    // bottom row → Atlantic
        }
        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific);            // left column → Pacific
            dfs(heights, r, cols - 1, atlantic);    // right column → Atlantic
        }

        // Cells reachable from both oceans
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(Arrays.asList(r, c));
                }
            }
        }
        return result;
    }

    // Climb uphill from (r, c), marking every cell that can drain down to this ocean
    private void dfs(int[][] heights, int r, int c, boolean[][] reach) {
        if (reach[r][c]) return;            // already marked
        reach[r][c] = true;

        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols
                    && heights[nr][nc] >= heights[r][c]) {   // uphill or flat
                dfs(heights, nr, nc, reach);
            }
        }
    }
}