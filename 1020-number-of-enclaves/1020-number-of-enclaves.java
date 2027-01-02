class Solution {

    public void Dfs(int i,int j,int[][] grid,boolean [][] vis) {
        int m=grid.length;
        int n=grid[0].length;

        //boundries
        if(i<0 || j<0 || i>=m || j>=n) return ;

        //skip water and visited lands
        if(grid[i][j]==0 || vis[i][j]) return ;

        vis[i][j]=true;

        Dfs(i-1,j,grid,vis);
        Dfs(i+1,j,grid,vis);
        Dfs(i,j+1,grid,vis);
        Dfs(i,j-1,grid,vis);

    }

    public int numEnclaves(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] vis=new boolean[m][n];
        
        //for check to which land are accesable from boundry lands .manze 0 col/rows vr asnaryla land pasun accesskarn possible aahe ka nahi 

        // this for first and last row
        for(int k=0;k<n;k++){
            if(grid[0][k]==1){
                Dfs(0,k,grid,vis);
            }
            if(grid[m-1][k]==1){
                Dfs(m-1,k,grid,vis);
            }
        }

         // this for first and last colm
        for(int k=0;k<m;k++){
            if(grid[k][0]==1){
                Dfs(k,0,grid,vis);
            }
            if(grid[k][n-1]==1){
                Dfs(k,n-1,grid,vis);
            }
        }

        // to check and count which lands remains non accesable from boundryland
        int count=0;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {  
                if(grid[i][j]==1 && !vis[i][j]){
                    count++;
                }
            }
        }
        return count;
    }
    
}