class Solution {
    public int maxSubArray(int[] nums) {
        int current = nums[0];   // best sum of a subarray ending here
        int best = nums[0];      // best sum seen anywhere

        for (int i = 1; i < nums.length; i++) {
            // Extend the previous subarray, or start a new one at nums[i]
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }

        return best;
    }
}