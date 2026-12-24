class Solution {
    Integer[][] dp;
    public int uniquePaths(int m, int n) {
        dp = new Integer[m][n];
        return getPaths(m, n, 0, 0);
    }
    public int getPaths(int n, int m, int i, int j){
        if(i == n-1 && j == m-1) return 1;
        else if(i>=n || j>=m) return 0;
        else{
            if(dp[i][j] != null) return dp[i][j];
            return dp[i][j] = getPaths(n, m, i+1, j) + getPaths(n, m, i, j+1);
        }
    }
}
