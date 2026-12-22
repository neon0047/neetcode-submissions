class KthLargest {
    PriorityQueue<Integer> pq;
    int size;
    public KthLargest(int k, int[] nums) {
        size = k;
        pq = new PriorityQueue<>();
        for(int n: nums){
            add(n);
        }
    }
    
    public int add(int val) {
        if(pq.size()<size) pq.offer(val);
        else if(val>pq.peek()){
            pq.poll();
            pq.offer(val);
        }
        return pq.peek();
    }
}
