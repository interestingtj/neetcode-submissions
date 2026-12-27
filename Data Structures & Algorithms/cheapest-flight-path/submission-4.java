class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src]=0;
        for(int i=0;i<=k;i++){
            int[] dist_copy=Arrays.copyOf(dist,n);
            for(int[] f:flights){
                int cur=f[0];
                int next=f[1];
                int price=f[2];
                if(dist_copy[cur]==Integer.MAX_VALUE){
                    continue;
                }
                else{
                    dist[next]=Math.min(dist[next],dist_copy[cur]+price);
                }
                
            }
        }
        if(dist[dst]==Integer.MAX_VALUE){
            return -1;
        }
        return dist[dst];
    }
}
