class Solution {
    public static void  dfs(char[][] board,int[][] vis,int m,int n){
        if(m>=board.length || m<0 || n>=board[m].length || n<0 || board[m][n]=='X' || vis[m][n]==1){
            return;
        }
        vis[m][n]=1;
        dfs(board,vis,m+1,n);
        dfs(board,vis,m,n+1);
        dfs(board,vis,m-1,n);
        dfs(board,vis,m,n-1); 
    }
    public void solve(char[][] board) {
       int vis[][]=new int[board.length][board[0].length];
        // Left boundary
        for(int i=0;i<board.length;i++){
            if(board[i][0]=='O'){
                dfs(board,vis,i,0);
            }
        }
        // Top boundary
        for(int i=0;i<board[0].length;i++){
            if(board[0][i]=='O'){
                dfs(board,vis,0,i);
            }
        }
        // Bottom boundary
        for(int i=0;i<board[0].length;i++){
            if(board[board.length-1][i]=='O'){
                dfs(board,vis,board.length-1,i);
            }
        }
        // Right boundary
        for(int i=0;i<board.length;i++){
            if(board[i][board[0].length-1]=='O'){
                dfs(board,vis,i,board[0].length-1);
            }
        }
       for(int i=0;i<board.length;i++){
        for(int j=0;j<board[i].length;j++){
            if(vis[i][j]==1){
                board[i][j]='O';
            }else{
                board[i][j]='X';
            }
        }
       } 
    }
}