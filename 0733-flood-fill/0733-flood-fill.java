class Solution {


    public void Dfs(int[][] image,int i,int j,int color,int originalcolor){
        int m = image.length;
        int n = image[0].length;

        if(i<0 || j<0 || i>=m || j>=n || image[i][j]!=originalcolor) return ;

       
        image[i][j]=color;

        Dfs(image,i-1,j,color,originalcolor);
        Dfs(image,i+1,j,color,originalcolor);
        Dfs(image,i,j-1,color,originalcolor);
        Dfs(image,i,j+1,color,originalcolor);
        

    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int originalcolor=image[sr][sc];
        if(color==originalcolor) return image;
       
       
        Dfs(image,sr,sc,color,originalcolor);
        return image;
    }
}