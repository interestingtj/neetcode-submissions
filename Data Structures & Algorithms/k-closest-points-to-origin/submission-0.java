class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Double> heap=new PriorityQueue<>();
        double[] dis = new double[points.length];
        for(int i=0;i<points.length;i++){
            dis[i] = distance(points[i][0],points[i][1]);
            heap.add(dis[i]);
        }
        double max=0;
        for(int i=0;i<k;i++){
            max=heap.poll();
        }
        int[][] res = new int[k][2];
        int count=0;
        for(int i=0;i<dis.length;i++){
            if(dis[i]<=max){
                res[count][0]=points[i][0];
                res[count][1]=points[i][1];
                count++;
            }
        }
        return res;


    }
    public double distance(int x,int y){
        return Math.sqrt(x*x + y*y);
    }
}
