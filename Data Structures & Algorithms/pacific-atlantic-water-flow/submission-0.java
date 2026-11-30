class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Queue<int[]> pacific = new LinkedList();
        Queue<int[]> atlantic = new LinkedList();
        int n = heights.length, m = heights[0].length;
        boolean[][] visPac = new boolean[n][m];
        boolean[][] visAtl = new boolean[n][m];
        for(int i = 0; i<n; i++){
            visPac[i][0] = true;
            visAtl[i][m-1] = true;
            pacific.offer(new int[]{i, 0});
            atlantic.offer(new int[]{i, m - 1});
        }
        for(int j = 0; j<m; j++){
            visPac[0][j] = true;
            visAtl[n-1][j] = true;
            pacific.offer(new int[]{0, j});
            atlantic.offer(new int[]{n - 1, j});
        }
        
        bfs(heights, visPac, pacific);
        bfs(heights, visAtl, atlantic);
        List<List<Integer>> res = new ArrayList();
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(visPac[i][j] && visAtl[i][j]){
                    res.add(Arrays.asList(new Integer[]{i, j}));
                }
            }
        }
        return res;
    }
    public void bfs(int[][] heights, boolean[][] vis, Queue<int[]> q){
        int[][] dir = {{0, 1},{1, 0},{-1, 0},{0, -1}};
        while(!q.isEmpty()){
            int[] coord = q.poll();
            for(int[] d: dir){
                int newX = coord[0] + d[0], newY = coord[1] + d[1];
                if(newX>=0 && newX<heights.length && newY>=0 && newY<heights[0].length 
                        && !vis[newX][newY] 
                        && heights[newX][newY]>= heights[coord[0]][coord[1]]){
                    vis[newX][newY] = true;
                    q.offer(new int[]{newX, newY});
                }
            }
        }
    }
}
