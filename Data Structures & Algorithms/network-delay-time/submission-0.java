class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList();
        for(int i = 0; i<=n; i++) adj.add(new ArrayList());
        for(int[] e: times){
            adj.get(e[0]).add(new int[]{e[1], e[2]});
        }
        Integer[] dis = new Integer[n+1];
        
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((int[] a, int[] b) -> a[1] - b[1]);
        pq.offer(new int[]{k, 0});
        while(!pq.isEmpty()){
            int[] node = pq.poll();
            for(int[] nbr: adj.get(node[0])){
                int nbrDis = node[1] + nbr[1];
                if(nbrDis<dis[nbr[0]]){
                    dis[nbr[0]] = nbrDis;
                    pq.offer(new int[]{nbr[0], nbrDis}); 
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i = 1; i<dis.length; i++){
            if(dis[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dis[i]);
        }
        return max;
    }
}
