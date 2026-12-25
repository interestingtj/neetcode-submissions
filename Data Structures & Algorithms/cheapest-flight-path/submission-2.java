class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer,List<int[]>> map=new HashMap<>();
        for(int[] f:flights){
            if(!map.containsKey(f[0])){
                map.put(f[0],new ArrayList<>());
            }
            map.get(f[0]).add(new int[]{f[1],f[2]});
        }
        int[][] dist=new int[n][k+2];
        for(int[] d:dist){
            Arrays.fill(d,Integer.MAX_VALUE);
        }
        

        PriorityQueue<int[]> heap=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1])); //current, cost, count
        heap.offer(new int[]{src,0,0});
        while(!heap.isEmpty()){
            int[] cur=heap.poll();
            int curr=cur[0];
            int cost=cur[1];
            int count=cur[2];
            
            if(curr==dst){
                return cost;
            }
            if(count>=k+1){
                continue;
            }
            if(!map.containsKey(curr)){
                continue;
            }
            for(int[] a:map.get(curr)){
                int next=a[0];
                int price=a[1];
                if(cost+price<dist[next][count+1]){
                    dist[next][count+1]=cost+price;
                    heap.offer(new int[]{next,cost+price,count+1});
                }
                
            }
        }
        return -1;
    }
}
