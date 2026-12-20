class KthLargest {

    PriorityQueue<Integer> pq;
    int K;
    public KthLargest(int k, int[] nums) {
        K=k;
        pq = new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.offer(nums[i]);
        }
    }
    
    public int add(int val) {
        pq.offer(val);
        while(pq.size()>K){
            pq.poll();
        }
        return pq.peek();
    }
}
