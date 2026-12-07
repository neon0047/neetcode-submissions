class Solution {
    Integer[] dp;
    public int minCostClimbingStairs(int[] cost) {
        dp = new Integer[cost.length];
        return Math.min(getMin(cost, 0), getMin(cost, 1));
    }
    public int getMin(int[] cost, int i){
        if(i>=cost.length){
            return 0;
        }
        if(dp[i] != null) return dp[i];
        return dp[i] = Math.min(getMin(cost, i+1), getMin(cost, i+2)) + cost[i];
    }
}
