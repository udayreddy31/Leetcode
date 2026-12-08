class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums,0,res,new ArrayList<>());
        return res;
    }
    void helper(int [] nums ,int index,List<List<Integer>> res, List<Integer> curr)
    {
        if(index == nums.length)
        {
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[index]);
        helper(nums,index+1,res,curr);
        curr.remove(curr.size()-1);
        helper(nums,index+1,res,curr);
    }
}