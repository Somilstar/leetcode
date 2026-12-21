class Solution {

    public boolean exist(char[][] board, String word) {
        // Try starting from every cell
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (dfs(board, word, r, c, 0)) {
                    return true;        // found it, stop searching
                }
            }
        }
        return false;
    }

    // Can we match word[i..end] starting at cell (r, c)?
    private boolean dfs(char[][] board, String word, int r, int c, int i) {
        // Matched every letter
        if (i == word.length()) {
            return true;
        }

        // Outside the grid
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
            return false;
        }

        // Wrong letter (this also catches '#', a used cell)
        if (board[r][c] != word.charAt(i)) {
            return false;
        }

        // Mark this cell as used
        char saved = board[r][c];
        board[r][c] = '#';

        // Look for the next letter in all 4 directions
        boolean found = dfs(board, word, r - 1, c, i + 1)    // up
                     || dfs(board, word, r + 1, c, i + 1)    // down
                     || dfs(board, word, r, c - 1, i + 1)    // left
                     || dfs(board, word, r, c + 1, i + 1);   // right

        // Backtrack: restore the cell
        board[r][c] = saved;

        return found;
    }
}