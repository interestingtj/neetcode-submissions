class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res=0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    res=Math.max(res,island(grid,i,j));
                }
            }
        }
        return res;
    }


    public int island(int[][] grid,int x,int y){
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length || grid[x][y] == 0) {
            return 0;
        }
        grid[x][y] = 0;
        int area = 1;
        
        area += island(grid, x - 1, y);
        area += island(grid, x + 1, y);
        area += island(grid, x, y - 1);
        area += island(grid, x, y + 1);

        return area;
    }




}
