class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> list=new ArrayList<>();
        int[] inter=new int[2];
        inter[0]=intervals[0][0];
        inter[1]=intervals[0][1];
        for(int i=0;i<intervals.length;i++){
            
            if(intervals[i][0]<=inter[1]){
                inter[1]=Math.max(inter[1],intervals[i][1]); //merge
            }
            else{
                list.add(new int[]{inter[0],inter[1]});
                inter[0]=intervals[i][0];
                inter[1]=intervals[i][1];
            }

            if(i==intervals.length-1){
                list.add(inter);
            }

        }
        int[][] res=new int[list.size()][2];
        for(int i=0;i<list.size();i++){
            res[i]=list.get(i);
        }
        return res;
    }
}
