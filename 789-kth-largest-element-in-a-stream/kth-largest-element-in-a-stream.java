class KthLargest {

    private PriorityQueue<Integer> minHeap;   // holds the k largest scores
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minHeap = new PriorityQueue<>();      // min-heap by default
        for (int num : nums) {
            add(num);                         // reuse add() to fill the heap
        }
    }

    public int add(int val) {
        minHeap.offer(val);                   // add the new score

        if (minHeap.size() > k) {
            minHeap.poll();                   // drop the smallest, it's not in the top k
        }

        return minHeap.peek();                // smallest of the top k = k-th largest
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */