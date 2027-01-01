class Solution {


    public void Dfs(int[][] image,int i,int j,int color,int originalcolor,boolean[][] vis){
        int m = image.length;
        int n = image[0].length;

        if(i<0 || j<0 || i>=m || j>=n) return ;

        if(vis[i][j] || image[i][j]!=originalcolor) return ;

        vis[i][j]=true;
        image[i][j]=color;


        Dfs(image,i-1,j,color,originalcolor,vis);
        Dfs(image,i+1,j,color,originalcolor,vis);
        Dfs(image,i,j-1,color,originalcolor,vis);
        Dfs(image,i,j+1,color,originalcolor,vis);
        

    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int originalcolor=image[sr][sc];
        if(color==originalcolor) return image;
        boolean[][] vis=new boolean[m][n];
       
        Dfs(image,sr,sc,color,originalcolor,vis);
        return image;
    }
}