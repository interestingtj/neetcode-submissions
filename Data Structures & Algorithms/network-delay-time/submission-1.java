class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer,List<Integer>> map=new HashMap<>();
        int[][] time=new int[n+1][n+1];
        int[] nodeTime=new int[n+1];
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<times.length;i++){
            int x=times[i][0];
            int y=times[i][1];
            time[x][y]=times[i][2];
            if(y==k){
                continue;
            }
            if(!map.containsKey(x)){
                map.put(x,new ArrayList<>());
            }
            map.get(x).add(y);
        }
        nodeTime=findTime(nodeTime,k,map,time,0);
        int res=0;
        for(int i=1;i<n+1;i++){
            if(i!=k&&nodeTime[i]==0){
                return -1;
            }
            else{
                res=Math.max(res,nodeTime[i]);
            }
        }
        return res;

    }
    public int[] findTime(int[] nodeTime,int start,Map<Integer,List<Integer>> map,int[][] time,int curTime){
        if(!map.containsKey(start)){
            return nodeTime;
        }
        for(int end:map.get(start)){
            int t=time[start][end]+curTime;
            if(nodeTime[end]==0){
                nodeTime[end]=t;
                nodeTime=findTime(nodeTime,end,map,time,t);
            }
            else if(t<nodeTime[end]){
                nodeTime[end]=Math.min(nodeTime[end],t);
                nodeTime=findTime(nodeTime,end,map,time,t);
            }
            
        }
        return nodeTime;
    }
}
