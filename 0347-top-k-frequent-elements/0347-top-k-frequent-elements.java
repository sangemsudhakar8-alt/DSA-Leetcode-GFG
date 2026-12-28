class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer>[] buck = new ArrayList[nums.length+1];
        for(int key:map.keySet()){
            int freq = map.get(key);
            if(buck[freq]==null){
                buck[freq] = new ArrayList<>();
            }
            buck[freq].add(key);
        }
        int res[] = new int[k];
        int idx = 0;
        for(int freq=buck.length-1;freq>=0 &&idx<k;freq--){
            if(buck[freq]!=null){
                for(int num:buck[freq]){
                    res[idx++] = num;
                    if(idx ==k){
                        return res;
                    }
                }
            }
        }

     return res;   
    }
}