class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList();
        getSet(nums, 0, res, new ArrayList<Integer>(), target);
        return res;
    }
    public void getSet(int[] nums, int idx, List<List<Integer>> res, List<Integer> ls, int sum){
        
        if(idx == nums.length && sum == 0) {
            res.add(new ArrayList(ls));
            return;
        }
        if(idx == nums.length || sum<0){
            return;
        }

        getSet(nums, idx + 1, res, ls, sum);
        ls.add(nums[idx]);
        getSet(nums, idx, res, ls, sum - nums[idx]);
        ls.remove(ls.size()-1);


    }
}
