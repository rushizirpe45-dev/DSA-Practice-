class Solution {
    public void Bfs(int i,boolean[] vis,int[][] adj ){
        int n=adj.length;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        vis[i]=true;
        while(!q.isEmpty()){
            int front=q.remove();
            // vis[front]=true;
            for(int j=0;j<n;j++){
                if(adj[front][j]==1 && vis[j]!=true){
                    q.add(j);
                    vis[j]=true;
                }
            }
        
        }
    }
    public int findCircleNum(int[][] adj) {
        int n=adj.length;
        int count=0;
        boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                Bfs(i,vis,adj);
                count++;
            }
        } 
        return count;
    }
}