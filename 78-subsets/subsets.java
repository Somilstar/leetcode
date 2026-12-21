class Solution {
    private List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums, 0, new ArrayList<>());
        return result;
    }
    private void backtrack(int[] nums, int i, List<Integer> current) {
        if (i == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[i]);         
        backtrack(nums, i + 1, current);      
        current.remove(current.size() - 1);   
        backtrack(nums, i + 1, current);
    }
}