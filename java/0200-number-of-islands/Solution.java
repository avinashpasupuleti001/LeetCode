class Solution {
    public static void bfs(char[][] grid,Queue<int[]> q,int[][] vis){
     if(q.isEmpty()){
        return;
     }
     int[] a=q.poll();
     int i=a[0];
     int j=a[1];
     int []dr={-1,1,0,0};
     int []dc={0,0,-1,1};
     for(int k=0;k<4;k++){
        int nr=i+dr[k];
        int nc=j+dc[k];
        if(nr>=0 && nr<grid.length && 
              nc>=0 && nc<grid[0].length && 
              grid[nr][nc]=='1' && vis[nr][nc]==0){
             q.add(new int[]{nr, nc});
             vis[nr][nc]=1;
        }
     }
    bfs(grid,q,vis);
    }
    public int numIslands(char[][] grid) {
       int vis[][]=new int[grid.length][grid[0].length];
       Queue<int[]> q=new LinkedList<>();
       int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && vis[i][j]==0){
                    count++;
                    q.add(new int[]{i,j});
                    bfs(grid,q,vis);
                }
            }
        }
        return count;
    }
}