class Solution {
    public static void bfs(int[][] image,Queue<int[]> q,int oldcolor,int color,int[][] ans){
        if(q.isEmpty()){
            return;
        }
        int[] a=q.poll();
        int sr=a[0];
        int sc=a[1];
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        for(int i=0;i<4;i++){
            int nr=sr+dr[i];
            int nc=sc+dc[i];
            if(nr >= 0 && nr < image.length &&
               nc >= 0 && nc < image[0].length &&
               ans[nr][nc] == oldcolor){
               ans[nr][nc]=color;
               q.offer(new int[]{nr, nc});
            }
        }
        bfs(image,q,oldcolor,color,ans);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
         int oldcolor=image[sr][sc];
        if(oldcolor == color) {
            return image;
        }
        int[][] ans=new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++){
            for(int j=0;j<image[i].length;j++){
                ans[i][j]=image[i][j];
            }
        }
       Queue<int[]> q = new LinkedList<>();
       ans[sr][sc] = color;
       q.offer(new int[]{sr, sc});
        bfs(image,q,oldcolor,color,ans);
        return ans;
    }
}