class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(
                getDis(points[b]),
                getDis(points[a])
            )
        );
        for(int i = 0; i < points.length; i++){
            pq.offer(i);
            if(pq.size() > k){
                pq.poll();
            }
        }
        int[][] ans = new int[k][2];
        int i = 0;
        while(!pq.isEmpty()){
            int idx = pq.poll();
            ans[i++] = points[idx];
        }
        return ans;

    }
    public double getDis(int[] coord){
        return Math.sqrt(Math.pow(coord[0], 2) + Math.pow(coord[1], 2));
    }
}
