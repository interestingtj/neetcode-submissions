class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int[][] res=new int[heights.length][heights[0].length];
        //pacific
        Queue<int[]> queue=new LinkedList<>();
        for(int i=0;i<heights.length;i++){
            for(int j=0;j<heights[0].length;j++){
                if(i==0||j==0){
                    queue.add(new int[]{i,j});
                    res[i][j]=1;
                }
            }
        }
        while(!queue.isEmpty()){
            int[] a=queue.poll();
            int x=a[0];
            int y=a[1];
            //four direction
            if(x>0&&heights[x][y]<=heights[x-1][y]){
                if(res[x-1][y]==0){
                    res[x-1][y]=1;
                    queue.add(new int[]{x-1,y});
                }
            }
            if(x<heights.length-1&&heights[x][y]<=heights[x+1][y]){
                if(res[x+1][y]==0){
                    res[x+1][y]=1;
                    queue.add(new int[]{x+1,y});
                }
            }
            if(y>0&&heights[x][y]<=heights[x][y-1]){
                if(res[x][y-1]==0){
                    res[x][y-1]=1;
                    queue.add(new int[]{x,y-1});
                }
            }
            if(y<heights[0].length-1&&heights[x][y]<=heights[x][y+1]){
                if(res[x][y+1]==0){
                    res[x][y+1]=1;
                    queue.add(new int[]{x,y+1});
                }
            }
        }

        //atlantic
        for(int i=heights.length-1;i>=0;i--){
            for(int j=heights[0].length-1;j>=0;j--){
                if(i==heights.length-1||j==heights[0].length-1){
                    queue.add(new int[]{i,j});
                    res[i][j]+=2;
                }
            }
        }
        while(!queue.isEmpty()){
            int[] a=queue.poll();
            int x=a[0];
            int y=a[1];
            //four direction
            if(x>0&&heights[x][y]<=heights[x-1][y]){
                if(res[x-1][y]<2){
                    res[x-1][y]+=2;
                    queue.add(new int[]{x-1,y});
                }
            }
            if(x<heights.length-1&&heights[x][y]<=heights[x+1][y]){
                if(res[x+1][y]<2){
                    res[x+1][y]+=2;
                    queue.add(new int[]{x+1,y});
                }
            }
            if(y>0&&heights[x][y]<=heights[x][y-1]){
                if(res[x][y-1]<2){
                    res[x][y-1]+=2;
                    queue.add(new int[]{x,y-1});
                }
            }
            if(y<heights[0].length-1&&heights[x][y]<=heights[x][y+1]){
                if(res[x][y+1]<2){
                    res[x][y+1]+=2;
                    queue.add(new int[]{x,y+1});
                }
            }
        }
        List<List<Integer>> list=new ArrayList<>();
        for(int i=heights.length-1;i>=0;i--){
            for(int j=heights[0].length-1;j>=0;j--){
                if(res[i][j]==3){
                    list.add(new ArrayList<>(Arrays.asList(i,j)));
                }
            }
        }
        return list;

    }
}
