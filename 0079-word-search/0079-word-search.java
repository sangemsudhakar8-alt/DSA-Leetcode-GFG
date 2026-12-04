class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(solve(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
        
        
    }
    private boolean solve(char[][] board,String word,int r,int c,int ind){
        if(ind == word.length()){
            return true;
        }
        if(r<0||c<0||r>=board.length||c>=board[0].length||board[r][c]!=word.charAt(ind))
        return false;
        char temp = board[r][c];
        board[r][c] ='#';
        boolean found =solve(board,word,r+1,c,ind+1)||solve(board,word,r-1,c,ind+1)||solve(board,word,r,c+1,ind+1)||solve(board,word,r,c-1,ind+1);
        board[r][c] =temp;
        return found;
    }
}