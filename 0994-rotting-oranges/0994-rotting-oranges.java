class Solution {
    public int orangesRotting(int[][] grid) {
        if(grid == null||grid.length==0){
            return -1;
        }
        int rows= grid.length;
        int cols= grid[0].length;
        Queue<int[]> queue= new LinkedList<>();
        int freshcount=0;

        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                if(grid[r][c]==2){
                    queue.offer(new int[]{r,c});
                }else if(grid[r][c]==1){
                    freshcount++;
                }
            }
        }
        if(freshcount == 0) return 0;

        int minutes =0;
        int [][]directions={{-1,0},{1,0},{0,-1},{0,1}};

        while(!queue.isEmpty() && freshcount>0){
            int size= queue.size();
            minutes++;

            for(int i=0;i<size;i++){
                int[] current= queue.poll();
                int r=current[0];
                int c= current[1];

                for(int[]dir:directions){
                    int newrow=r + dir[0];
                    int newcol=c + dir[1];

                    if(newrow<0 || newrow>=rows || newcol<0 || newcol>=cols || grid[newrow][newcol] != 1){
                        continue;
                    }
                    grid[newrow][newcol] = 2;
                    freshcount--;
                    queue.offer(new int[]{newrow,newcol});


                }
            }
        }
        return freshcount==0 ? minutes :-1;
    }
}