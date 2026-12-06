class Solution {
    public int orangesRotting(int[][] grid) {
        int countF=0; //fresh
        int countR=0; //rotten
        Queue<int[]> queue=new LinkedList<>();

        //scan
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    countF++;
                }
                else if(grid[i][j]==2){
                    queue.add(new int[]{i,j});
                    countR++;
                }
            }
        }
        int count=0; //fresh to rotten
        int res=0;
        while(countR>0){
            //loop countR
            int times=countR;
            countR=0;
            int flag=0; //if fresh to rotten
            for(int k=0;k<times;k++){
                
                int[] p=queue.poll();
                int i=p[0];
                int j=p[1];
                //up
                if(i>0&&grid[i-1][j]==1){
                    queue.add(new int[]{i-1,j});
                    grid[i-1][j]=2;
                    countR++;
                    countF--;
                    flag=1;
                }
                //down
                if(i<grid.length-1&&grid[i+1][j]==1){
                    queue.add(new int[]{i+1,j});
                    grid[i+1][j]=2;
                    countR++;
                    countF--;
                    flag=1;
                }
                //left
                if(j>0&&grid[i][j-1]==1){
                    queue.add(new int[]{i,j-1});
                    grid[i][j-1]=2;
                    countR++;
                    countF--;
                    flag=1;
                }
                //right
                if(j<grid[0].length-1&&grid[i][j+1]==1){
                    queue.add(new int[]{i,j+1});
                    grid[i][j+1]=2;
                    countR++;
                    countF--;
                    flag=1;
                }               
            }
            if(flag==1)
                res++;

        }
        if(countF==0){
            return res;
        }
        else{
            return -1;
        }

        
    }
}
