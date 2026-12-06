class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> list=new ArrayList<>();
        for(int i=0;i<n+1;i++){ //node starts from 1
            list.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            int from=times[i][0];
            int to=times[i][1];
            int time=times[i][2];
            list.get(from).add(new int[]{to,time});
        }
        int[] time=new int[n+1];

        Arrays.fill(time,Integer.MAX_VALUE);
        time[k]=0;
        PriorityQueue<int[]> heap=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        heap.offer(new int[]{k,time[k]});
        while(!heap.isEmpty()){
            int[] a=heap.poll(); //a = [current node, time from k to current node]

            if(a[1]>time[a[0]]){
                continue;
            }

            List<int[]> timeList=list.get(a[0]);
            for(int[] i:timeList){ //i = [next node, time from current node to next node]
                //k to next node
                int nexttime=a[1]+i[1];
                if(nexttime<time[i[0]]){
                    time[i[0]]=nexttime;
                    heap.offer(new int[]{i[0],nexttime});
                }
            }

        }
        //check if all node
        int res=0;
        for(int i=1;i<time.length;i++){
            if(time[i]==Integer.MAX_VALUE){
                return -1;
            }
            else{
                res=Math.max(res,time[i]);
            }
        }
        return res;


    }
}
