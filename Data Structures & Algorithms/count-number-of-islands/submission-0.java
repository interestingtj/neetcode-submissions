class Solution {
    public int numIslands(char[][] grid) {
        int[][] searched=new int[grid.length][grid[0].length];
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'&&searched[i][j]==0){
                    find_island(i,j,grid,searched);
                    count++;
                }
            }
        }
        return count;
    }
    public void find_island(int x,int y,char[][] grid,int[][] searched){
        //set 1
        if(searched[x][y]==1){
            return;
        }
        else{
            searched[x][y]=1;
        }
        
        //up
        if(y>0&&grid[x][y-1]=='1'){
            find_island(x,y-1,grid,searched);
        }
        //down
        if(y<grid[0].length-1&&grid[x][y+1]=='1'){
            find_island(x,y+1,grid,searched);
        }
        //left
        if(x>0&&grid[x-1][y]=='1'){
            find_island(x-1,y,grid,searched);
        }
        //right
        if(x<grid.length-1&&grid[x+1][y]=='1'){
            find_island(x+1,y,grid,searched);
        } 
    }
}
