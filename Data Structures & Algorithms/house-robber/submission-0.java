class Solution {
    public int rob(int[] nums) {
        int len=nums.length;
        if(len==1){
            return nums[0];
        }

        int[] dp=new int[nums.length+1];
        dp[1]=nums[0];
        for(int i=2;i<nums.length+1;i++){
            dp[i]=Math.max(dp[i-2]+nums[i-1],dp[i-1]);  //第i-1
        }
        return dp[len];

    }
}
