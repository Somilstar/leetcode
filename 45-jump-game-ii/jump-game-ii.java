class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;   // last index reachable with 'jumps' jumps
        int farthest = 0;     // farthest index reachable with one more jump

        // Stop before the last index: once we're there, no more jumps are needed
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            // Finished looking at the current level, so we must jump
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                // Optional early exit: the next level already covers the end
                if (currentEnd >= nums.length - 1) {
                    break;
                }
            }
        }

        return jumps;
    }
}