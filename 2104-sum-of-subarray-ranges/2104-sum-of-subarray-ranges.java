class Solution {
    public long subArrayRanges(int[] nums) {
        return sumf(nums,0);
    }
    private long sumf(int nums[],int start){
        if(start == nums.length){
            return 0;
        }
        long curr = expand(nums,start,start,nums[start],nums[start]);
        return curr+sumf(nums,start+1);
    }
    private long expand(int nums[],int start,int end,int minval,int maxval){
        if(end == nums.length){
            return 0;
        }
        minval = Math.min(minval,nums[end]);
        maxval = Math.max(maxval,nums[end]);
        long range =(long)maxval-minval;
        return range +expand(nums,start,end+1,minval,maxval);
    }
}