class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        int leftrow[] = new int[n];
        int upper[] = new int[2*n-1];
        int lower[] = new int[2*n-1];
        solve(0,board,ans,leftrow,upper,lower,n);
        return ans;  
    }
    private void solve(int col, char[][] board,List<List<String>> ans,int[] leftrow,int[] upper,int[] lower,int n){
        if(col==n){
            List<String> list = new ArrayList<>();
            for(int i=0;i<n;i++){
                list.add(new String(board[i]));
            }
            ans.add(list);
            return;
        }
        for(int row =0;row<n;row++){
            if(leftrow[row] ==0 && lower[row+col]==0 && upper[n-1+col-row]==0){
                board[row][col]='Q';
                leftrow[row] =1;
                lower[row+col] =1;
                upper[n-1+col-row]=1;
                solve(col+1,board,ans,leftrow,upper,lower,n);
                board[row][col]='.';
                leftrow[row] =0;
                lower[row+col] =0;
                upper[n-1+col-row]=0;
            }
        }
    }
}