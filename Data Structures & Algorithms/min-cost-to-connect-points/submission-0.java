class Solution {
    public int minCostConnectPoints(int[][] points) {
        List<List<Integer>> adj = new ArrayList();
        int n = points.length;
        for(int i = 0; i<n; i++){
            adj.add(new ArrayList());
        }
        for(int i = 0; i<n; i++){
            for(int v = 0; v<n; v++){
                int manD = Math.abs(points[i][0] - points[v][0]) + Math.abs(points[i][1] - points[v][1]);
                adj.get(i).add(manD);
            }
        }
        int minDis = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        pq.offer(new int[]{0, 0});
        int[] dis = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(dis, Integer.MAX_VALUE);
        while(!pq.isEmpty()){
            int[] v = pq.poll();
            if(vis[v[0]]) continue;
            vis[v[0]] = true;
            minDis += v[1];
            for(int i = 0; i<n; i++){
                if(!vis[i]){
                    pq.offer(new int[]{i, adj.get(v[0]).get(i)});
                }
            }
            

        }
        return minDis;
    }
}
