class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int s0=0;
        int s1=0;
        
        for(int i=0;i<cost.length-1;i++){
            int s2=Math.min(s0+cost[i],s1+cost[i+1]);
            s0=s1;
            s1=s2;
        }
        return s1;
    }
}
