class Solution {
    public int numIslands(char[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    count++;
                    island(grid,i,j);
                }
            }
        }
        return count;
    }
    public void island(char[][] grid, int x, int y){
        if(x<0||y<0||x>=grid.length||y>=grid[0].length){
            return;
        }
        if(grid[x][y]=='0'){
            return;
        }
        else{
            grid[x][y]='0';
        }
        island(grid,x+1,y);
        island(grid,x,y+1);
        island(grid,x-1,y);
        island(grid,x,y-1);
    }
}
