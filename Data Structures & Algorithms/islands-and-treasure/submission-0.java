class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList();
        int n = grid.length, m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 0){
                    q.offer(new int[]{i, j});
                    vis[i][j] = true;
                }
            }
        }
        int[][] dir = {{0,1},{1,0},{0, -1},{-1,0}};
        int step = 0;
        while(!q.isEmpty()){
            int s = q.size();
            step++;
            for(int i = 0; i<s; i++){
                int[] coord = q.poll();
                for(int[] d: dir){
                    int newX = coord[0] + d[0];
                    int newY = coord[1] + d[1];
                    if(newX>=0 && newX<n && newY>=0 && newY<m
                    && !vis[newX][newY] && grid[newX][newY] != -1){
                        vis[newX][newY] = true;
                        q.offer(new int[]{newX, newY});
                        grid[newX][newY] = step;
                    }
                }
            }
        }
    }
}
