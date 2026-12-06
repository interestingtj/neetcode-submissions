class Solution {
    public int minCostConnectPoints(int[][] points) {
        boolean[] visit=new boolean[points.length];
        int[] minDist=new int[points.length];
        int res=0;
        int minNo=0;
        visit[minNo]=true;
        
        for(int i=0;i<points.length-1;i++){
            
            int newMinNo=0;
            int value=Integer.MAX_VALUE;
            for(int j=0;j<points.length;j++){ //update minDist
                if(visit[j]){
                    continue;
                }
                else{
                    int dist=Math.abs(points[minNo][0]-points[j][0])+Math.abs(points[minNo][1]-points[j][1]);
                    if(minDist[j]==0||minDist[j]>dist){
                        minDist[j]=dist;
                    }
                    if(minDist[j]<value){
                        value=minDist[j];
                        newMinNo=j;
                    }
                }
            }
            res=res+value;
            minNo=newMinNo;
            visit[minNo]=true;


        }
        return res;
    }
}
