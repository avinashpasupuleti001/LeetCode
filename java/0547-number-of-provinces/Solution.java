class Solution {
    public static void dfs(int i,int[] vis, ArrayList<ArrayList<Integer>> al){
        vis[i]=1;
        for(Integer a:al.get(i)){
            if(vis[a]==0)
            dfs(a,vis,al);
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int v=isConnected.length;
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<v+1;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++){
          for(int j=i+1;j<v;j++){
            if(isConnected[i][j]==1 && i!=j){
                al.get(i+1).add(j+1);
                al.get(j+1).add(i+1);
            }
          }
        }
        int []vis=new int[v+1];
        int count=0;
        for(int i=1;i<=v;i++){
            if(vis[i]==0){
                count++;
                dfs(i,vis,al);
            }
        }
        return count;
    }
}