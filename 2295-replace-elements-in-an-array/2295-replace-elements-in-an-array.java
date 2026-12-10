class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
         Map<Integer,Integer> indmap = new HashMap<>();
         for(int i=0;i<nums.length;i++){
            indmap.put(nums[i],i);
         }
         for(int[] op:operations){
            int old = op[0];
            int newv =op[1];
            int ind = indmap.get(old);
            nums[ind]=newv;
            indmap.remove(old);
            indmap.put(newv,ind);
         }
         return nums;
  
    }
}