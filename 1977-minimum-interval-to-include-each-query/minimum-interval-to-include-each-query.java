class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int qn = queries.length;

        // 1. Sort the intervals by left end
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Sort query POSITIONS by query value (so we can put answers back)
        Integer[] order = new Integer[qn];
        for (int j = 0; j < qn; j++) order[j] = j;
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));

        // 3. Min-heap of [size, right], smallest size on top
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int[] ans = new int[qn];
        int i = 0;                                  // next interval to add

        for (int pos : order) {
            int q = queries[pos];

            // Add every interval that starts at or before q
            while (i < n && intervals[i][0] <= q) {
                int left = intervals[i][0], right = intervals[i][1];
                minHeap.offer(new int[]{right - left + 1, right});
                i++;
            }

            // Remove intervals that end before q (they can't help any later query)
            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }

            // The top (if any) is the smallest interval containing q
            ans[pos] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return ans;
    }
}