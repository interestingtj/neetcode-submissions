class Solution {
    public int swimInWater(int[][] grid) {
        PriorityQueue<int[]> queue=new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        int[][] directions=new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
        queue.offer(new int[]{0,0,grid[0][0]});
        boolean[][] visited=new boolean[grid.length][grid[0].length];
        int res=grid[0][0];
        while(!queue.isEmpty()){
            int[] curr=queue.poll();
            int x=curr[0];
            int y=curr[1];
            int l=curr[2];
            res=Math.max(res,l);
            if(x==grid.length-1&&y==grid[0].length-1){
                return res;
            }
            for(int[] d:directions){
                int newx=d[0]+x;
                int newy=d[1]+y;
                if(newx>=0&&newx<grid.length&&newy>=0&&newy<grid[0].length&&!visited[newx][newy]){
                    queue.offer(new int[]{newx,newy,grid[newx][newy]});
                    visited[newx][newy]=true;
                }
            }
        }
        return res;
    }
}
