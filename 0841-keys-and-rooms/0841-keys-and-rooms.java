class Solution {

    public void Bfs(int i,boolean[] vis,List<List<Integer>> adj ){
        int n=adj.size();
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        vis[i]=true;
        while(!q.isEmpty()){
            int front=q.remove();
            List<Integer> list=adj.get(front);
            for(int j : list){
                    if(vis[j]!=true){
                        q.add(j);
                        vis[j]=true;
                    }
            }
        }
    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean[] vis=new boolean[n];
        vis[0]=true;
        for(int j=0;j<n;j++){
            Bfs(0,vis,rooms);
        }
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                return false;
            }
        }
        return true;   
    }
    
}