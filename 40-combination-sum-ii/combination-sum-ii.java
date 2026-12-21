class Solution {

    private List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);           // puts duplicates next to each other
        backtrack(candidates, 0, target, new ArrayList<>());
        return result;
    }

    private void backtrack(int[] candidates, int start, int remaining, List<Integer> current) {
        // Hit the target exactly
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Skip duplicates at the SAME level
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Sorted, so if this is too big, everything after is too
            if (candidates[i] > remaining) {
                break;
            }

            current.add(candidates[i]);                                         // choose
            backtrack(candidates, i + 1, remaining - candidates[i], current);   // explore (i+1: use once)
            current.remove(current.size() - 1);                                 // undo
        }
    }
}