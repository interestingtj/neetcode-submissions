class Solution {
    public int climbStairs(int n) {
        if(n<3){
            return n;
        }
        int s0=1;
        int s1=2;
        for(int i=2;i<n;i++){
            int s2=s0+s1;
            s0=s1;
            s1=s2;
        }
        return s1;
    }
}
