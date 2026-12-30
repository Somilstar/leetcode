class Solution {
    public int maxProduct(int[] nums) {
        int curMax = nums[0];    // largest product ending here
        int curMin = nums[0];    // smallest product ending here
        int best = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];

            // Save curMax BEFORE changing it: curMin needs the old value
            int tempMax = Math.max(x, Math.max(x * curMax, x * curMin));
            curMin      = Math.min(x, Math.min(x * curMax, x * curMin));
            curMax      = tempMax;

            best = Math.max(best, curMax);
        }
        return best;
    }
}