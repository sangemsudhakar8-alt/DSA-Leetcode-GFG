class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        backtrack(0,nums,ds,res);
        return res;    
    }
    private void backtrack(int ind,int[] nums,List<Integer> ds,List<List<Integer>> res){
        if(ind == nums.length){
            res.add(new ArrayList<>(ds));
            return;
        }
        ds.add(nums[ind]);
        backtrack(ind+1,nums,ds,res);
        ds.remove(ds.size()-1);
        backtrack(ind+1,nums,ds,res);
    }
}