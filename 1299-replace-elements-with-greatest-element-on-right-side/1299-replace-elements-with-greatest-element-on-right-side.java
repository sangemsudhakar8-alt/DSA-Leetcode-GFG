class Solution {
    public int[] replaceElements(int[] arr) {
     int maxr=-1;
     for(int i=arr.length-1;i>=0;i--){
        int curr = arr[i];
        arr[i] = maxr;
        if(curr>maxr){
            maxr = curr;
        }
     }
     return arr;  
    }
}