class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] inc = new int[n];
        inc[0] = nums[0];
        int[] ex = new int[n];
        for(int i = 1; i<n; i++){
            inc[i] = ex[i-1] + nums[i];
            ex[i] = Math.max(inc[i-1], ex[i-1]);
        }
        return Math.max(inc[n-1], ex[n-1]);
    }
}
