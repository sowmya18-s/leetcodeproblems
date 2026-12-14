class Solution {
    public boolean generate(int index,int i,int j,char[][] arr,String s,boolean[][] visited){
        if(index==s.length()){
            return true;
        }
        //left
        if(j>0&&s.charAt(index)==arr[i][j-1]&&!visited[i][j-1]){
            visited[i][j-1]=true;
            if(generate(index+1,i,j-1,arr,s,visited)){
                return true;
            }
            visited[i][j-1]=false;
        }
        //right
        if(j<arr[0].length-1&&s.charAt(index)==arr[i][j+1]&&!visited[i][j+1]){
            visited[i][j+1]=true;
            if(generate(index+1,i,j+1,arr,s,visited)){
                return true;
            }
            visited[i][j+1]=false;
        }
        //up
        if(i>0&&s.charAt(index)==arr[i-1][j]&&!visited[i-1][j]){
            visited[i-1][j]=true;
            if(generate(index+1,i-1,j,arr,s,visited)){
                return true;
            }
            visited[i-1][j]=false;
        }
        //down
        if(i<arr.length-1&&s.charAt(index)==arr[i+1][j]&&!visited[i+1][j]){
            visited[i+1][j]=true;
            if(generate(index+1,i+1,j,arr,s,visited)){
                return true;
            }
            visited[i+1][j]=false;
        }
        return false;

    } 
    public boolean exist(char[][] board, String word) {
        boolean[][] visited=new boolean[board.length][board[0].length];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                visited[i][j]=true;
                if(word.charAt(0)==board[i][j]&&generate(1,i,j,board,word,visited)){
                    return true;
                }
                visited[i][j]=false;
            }
        }
        return false;
    }
}