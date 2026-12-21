class Solution {

    private List<List<String>> result = new ArrayList<>();

    public List<List<String>> partition(String s) {
        backtrack(s, 0, new ArrayList<>());
        return result;
    }

    // start = where the next piece begins
    private void backtrack(String s, int start, List<String> current) {
        // Used the whole string, so every piece is a palindrome
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every possible end for the next piece
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                current.add(s.substring(start, end + 1));   // choose
                backtrack(s, end + 1, current);             // explore the rest
                current.remove(current.size() - 1);         // undo
            }
        }
    }

    // Two pointers moving toward the middle
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}