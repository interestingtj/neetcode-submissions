class Solution {

    int inf = 2147483647;
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue=new LinkedList<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    queue.add(new int[]{i,j});
                }
            }
        }

        while(!queue.isEmpty()){
            int[] loc=queue.poll();
            int x=loc[0];
            int y=loc[1];
            if(x>0&&grid[x-1][y]>0){
                if(grid[x-1][y]==inf){
                    grid[x-1][y]=grid[x][y]+1;
                    queue.add(new int[]{x-1,y});
                }
            }
            if(x<grid.length-1&&grid[x+1][y]>0){
                if(grid[x+1][y]==inf){
                    grid[x+1][y]=grid[x][y]+1;
                    queue.add(new int[]{x+1,y});
                }
            }
            if(y>0&&grid[x][y-1]>0){
                if(grid[x][y-1]==inf){
                    grid[x][y-1]=grid[x][y]+1;
                    queue.add(new int[]{x,y-1});
                }
            }
            if(y<grid[0].length-1&&grid[x][y+1]>0){
                if(grid[x][y+1]==inf){
                    grid[x][y+1]=grid[x][y]+1;
                    queue.add(new int[]{x,y+1});
                }
            }

        }
    
    }

}
