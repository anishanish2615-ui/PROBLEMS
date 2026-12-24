class Solution {
    private void dfs(int row,int col, int inicolor,int newcolor,int[][]ans,int[][]image,int[]delrow,int[]delcol){
        ans[row][col]=newcolor;
        int n= image.length;
        int m=image[0].length;
        for(int i=0;i<4;i++){
            int nrow=row+delrow[i];
            int ncol=col+delcol[i];
            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol]==inicolor && ans[nrow][ncol]!=newcolor){
                dfs(nrow,ncol,inicolor,newcolor,ans,image,delrow,delcol);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int newcolor=color;
        int inicolor=image[sr][sc];
        if(inicolor==newcolor){
            return image;
        }
        int[][]ans= new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++){
            ans[i]=image[i].clone();
        }
        int[] delrow={-1,0,+1,0};
        int[] delcol={0,+1,0,-1};

        dfs(sr,sc,inicolor,newcolor,ans,image,delrow,delcol);

        return ans;
    }
}

 
 