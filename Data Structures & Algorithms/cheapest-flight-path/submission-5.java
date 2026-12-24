class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] f: flights){
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }
        int[] dis = new int[n];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[src] = 0;
        Queue<int[]> q = new LinkedList();
        q.offer(new int[]{src, 0});
        while(!q.isEmpty() && k-->=0){
            int size = q.size();
            for(int i = 0; i<size; i++){
                int[] ap = q.poll();
                for(int[] nbr: adj.get(ap[0])){
                    int nbrDis = ap[1] + nbr[1];
                    if(nbrDis<dis[nbr[0]]){
                        dis[nbr[0]] = nbrDis;
                        q.offer(new int[]{nbr[0], nbrDis});
                    }
                }
            }
        }
        System.out.println(Arrays.toString(dis));
        return dis[dst] == Integer.MAX_VALUE ? -1 : dis[dst];

    }
}
