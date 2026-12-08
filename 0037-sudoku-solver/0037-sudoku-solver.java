class Solution {
    public boolean place(char x,int row,int col,char[][] board){
        for(int i=0;i<9;i++){
            if(board[row][i]==x){
                return false;
            }
            else if(board[i][col]==x){
                return false;
            }
            else if(board[3*(row/3)+(i/3)][3*(col/3)+(i%3)]==x){
                return false;
            }
        }
        return true;
    }
    public boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char s='1';s<='9';s++){
                        if(place(s,i,j,board)){
                            board[i][j]=s;
                            if(solve(board)==true){
                                return true;
                            }
                            else{
                                board[i][j]='.';
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public void solveSudoku(char[][] board) {
        solve(board);
    }
}