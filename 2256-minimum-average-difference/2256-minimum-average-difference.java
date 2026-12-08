class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans =0;
        long total=0,left=0,best=Long.MAX_VALUE;
        for(int x:nums)
        total+=x;
        for(int i=0;i<n;i++){
          left+=nums[i];
           long dif = Math.abs(left/(i+1)-(total-left)/Math.max(n-i-1,1)); 
           if(dif<best){
            best=dif;
            ans=i;
           }
        }
     return ans;   
    }
}