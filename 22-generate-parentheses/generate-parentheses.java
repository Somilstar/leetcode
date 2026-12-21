class Solution {

    private List<String> result = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtrack(new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(StringBuilder current, int open, int close, int n) {
        // All 2n characters placed, so this is a valid string
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }

        // Rule 1: can we open another bracket?
        if (open < n) {
            current.append('(');                          // choose
            backtrack(current, open + 1, close, n);       // explore
            current.deleteCharAt(current.length() - 1);   // undo
        }

        // Rule 2: can we close a bracket?
        if (close < open) {
            current.append(')');                          // choose
            backtrack(current, open, close + 1, n);       // explore
            current.deleteCharAt(current.length() - 1);   // undo
        }
    }
}