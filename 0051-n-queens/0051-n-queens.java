class Solution {
    public void generate(int col,List<List<String>> ans,char[][] board,int[] leftRow,int[] lowerRow,int[] upperRow,int n){
        if(col==n){
            ArrayList<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(leftRow[row]==0&&lowerRow[col+row]==0&&upperRow[n-1+col-row]==0){
                leftRow[row]=1;
                lowerRow[col+row]=1;
                upperRow[n-1+col-row]=1;
                board[row][col]='Q';
                generate(col+1,ans,board,leftRow,lowerRow,upperRow,n);
                board[row][col]='.';
                leftRow[row]=0;
                lowerRow[col+row]=0;
                upperRow[n-1+col-row]=0;
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        int[] leftRow=new int[n];
        int[] lowerRow=new int[2*n-1];
        int[] upperRow=new int[2*n-1];
        generate(0,ans,board,leftRow,lowerRow,upperRow,n);
        return ans;
    }
}