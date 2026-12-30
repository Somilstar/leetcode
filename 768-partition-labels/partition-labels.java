class Solution {
    public List<Integer> partitionLabels(String s) {
        // Step 1: last position of each letter
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;      // later positions overwrite earlier ones
        }

        // Step 2: walk and cut
        List<Integer> result = new ArrayList<>();
        int start = 0;   // where the current piece begins
        int end = 0;     // where the current piece must at least reach

        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);

            if (i == end) {
                // Every letter in this piece is finished, so cut
                result.add(end - start + 1);
                start = i + 1;
            }
        }

        return result;
    }
}