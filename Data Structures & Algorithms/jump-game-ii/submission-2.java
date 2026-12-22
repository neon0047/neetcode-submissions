class Solution {
    Integer[] dp;
    public int jump(int[] nums) {
        dp = new Integer[nums.length];
        return getMin(nums, 0);
    }
    public int getMin(int[] nums, int step){
        if(step >= nums.length -1) return 0;
        
        if(dp[step]!=null) return dp[step];

        int min  = 1000000;
        for(int i = 1; i<=nums[step]; i++){
            min = Math.min(getMin(nums, step + i), min);
        }
        return dp[step] = min+1;
    }
}
