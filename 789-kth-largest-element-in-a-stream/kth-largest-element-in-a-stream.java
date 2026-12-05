class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> minHeap;
    
    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            insert(num);
        }
    }
    
    public int add(int val) {
        insert(val);
        return minHeap.peek();
    }

    // Encapsulates the min-heap sizing logic
    private void insert(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) {
            minHeap.poll(); // Removes the smallest element, keeping only top k
        }
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */