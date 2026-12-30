class Solution {
    public boolean canJump(int[] nums) {
        int farthest = 0;   // farthest index we can reach so far

        for (int i = 0; i < nums.length; i++) {
            // We can't even reach index i, so we're stuck
            if (i > farthest) {
                return false;
            }

            // From i, we could reach up to i + nums[i]
            farthest = Math.max(farthest, i + nums[i]);

            // Already able to reach the end
            if (farthest >= nums.length - 1) {
                return true;
            }
        }

        return true;   // reached only for a single-element array (already at the end)
    }
}