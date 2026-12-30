class Solution {

    private int rows, cols;

    public void solve(char[][] board) {
        rows = board.length;
        cols = board[0].length;

        // Step 1: mark every 'O' connected to the border as safe ('T')
        for (int r = 0; r < rows; r++) {
            markSafe(board, r, 0);           // left edge
            markSafe(board, r, cols - 1);    // right edge
        }
        for (int c = 0; c < cols; c++) {
            markSafe(board, 0, c);           // top edge
            markSafe(board, rows - 1, c);    // bottom edge
        }

        // Step 2: flip surrounded 'O's, restore the safe ones
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';       // never reached from the edge, so captured
                } else if (board[r][c] == 'T') {
                    board[r][c] = 'O';       // safe, so put it back
                }
            }
        }
    }

    // DFS: turn this 'O' and every 'O' connected to it into 'T'
    private void markSafe(char[][] board, int r, int c) {
        if (r < 0 || c < 0 || r >= rows || c >= cols) return;
        if (board[r][c] != 'O') return;      // 'X', or already marked 'T'

        board[r][c] = 'T';

        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
    }
}