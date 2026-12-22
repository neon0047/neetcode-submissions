class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int n: stones) pq.offer(n);
        while(pq.size()>1){
            int s1 = pq.poll(), s2 = pq.poll();
            int leftOver = Math.abs(s1 - s2);
            if(leftOver != 0) pq.offer(leftOver);
        }
        if(!pq.isEmpty()) return pq.poll();
        return 0; 
    }
}
