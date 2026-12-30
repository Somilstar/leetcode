class Solution {

    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);        // odd-length palindromes centered at i
            count += expand(s, i, i + 1);    // even-length palindromes centered between i and i+1
        }
        return count;
    }

    // Counts the palindromes found while growing outward from this center
    private int expand(String s, int left, int right) {
        int found = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            found++;          // s[left..right] is a palindrome
            left--;
            right++;
        }
        return found;
    }
}