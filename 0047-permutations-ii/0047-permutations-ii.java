class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        permutation(0,nums,ans);
    return ans;    
    }

    private void permutation(int ind,int[] nums, List<List<Integer>> ans){
        if(ind == nums.length){
            List<Integer> ds = new ArrayList<>();
            for(int num:nums){
                ds.add(num);
            }
            ans.add(ds);
            return;
        }
        Set<Integer> used= new HashSet<>();
        for(int i=ind;i<nums.length;i++){
           if(used.contains(nums[i])){
            continue;
           } 
           used.add(nums[i]);
        swap(i,ind,nums);
        permutation(ind+1,nums,ans);
        swap(i,ind,nums);
        }
    }
    
    private void swap(int i,int j,int[] nums){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] =t;
    }
}