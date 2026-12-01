class Solution {
    Integer[] dp;
    public int climbStairs(int n) {
        dp = new Integer[n+1];
        return ways(n);
    }
    public int ways(int n){
        if(n<0) return 0;
        if(n == 0) return 1;
        if(dp[n] != null) return dp[n];
        return dp[n] = ways(n-1) + ways(n-2);
    }
}
