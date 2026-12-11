class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int low =0;
        int high =n-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            int maxr =0;
            for(int r=1;r<m;r++){
                if(mat[r][mid]>mat[maxr][mid]){
                    maxr=r;
                }
            }
            int curr = mat[maxr][mid];
            int left = (mid-1>=0)?mat[maxr][mid-1]:-1;
            int right = (mid+1<n)?mat[maxr][mid+1]:-1;
            if(curr>left&&curr>right){
                return new int[]{maxr,mid};
            }else if(right>curr){
                low=mid+1;
            }else{
                high = mid-1;
            }
        }
        return new int[]{-1,-1};
    }
}