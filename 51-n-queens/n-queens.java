class Solution {

    private List<List<String>> result = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        // Start with an empty board
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        boolean[] cols = new boolean[n];               // column taken?
        boolean[] diag = new boolean[2 * n - 1];       // ⤡ diagonal taken? (index r - c + n - 1)
        boolean[] antiDiag = new boolean[2 * n - 1];   // ⤢ diagonal taken? (index r + c)

        backtrack(0, n, board, cols, diag, antiDiag);
        return result;
    }

    private void backtrack(int row, int n, char[][] board,
                           boolean[] cols, boolean[] diag, boolean[] antiDiag) {
        // A queen is placed in every row, so this is a solution
        if (row == n) {
            result.add(buildBoard(board));
            return;
        }

        // Try every column in this row
        for (int col = 0; col < n; col++) {
            int d = row - col + n - 1;
            int a = row + col;

            // Is this square attacked?
            if (cols[col] || diag[d] || antiDiag[a]) {
                continue;
            }

            // Choose: place the queen and mark its lines
            board[row][col] = 'Q';
            cols[col] = diag[d] = antiDiag[a] = true;

            // Explore: move to the next row
            backtrack(row + 1, n, board, cols, diag, antiDiag);

            // Undo: remove the queen and unmark its lines
            board[row][col] = '.';
            cols[col] = diag[d] = antiDiag[a] = false;
        }
    }

    // Convert the board into the List<String> format LeetCode wants
    private List<String> buildBoard(char[][] board) {
        List<String> rows = new ArrayList<>();
        for (char[] row : board) {
            rows.add(new String(row));
        }
        return rows;
    }
}