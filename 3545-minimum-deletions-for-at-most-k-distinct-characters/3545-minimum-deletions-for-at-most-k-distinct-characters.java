class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);
        int rem = map.size()-k;
        int ans=0;
        for(int i=0;i<rem;i++){
            ans+=freq.get(i);
        }
        return ans;
    }
}