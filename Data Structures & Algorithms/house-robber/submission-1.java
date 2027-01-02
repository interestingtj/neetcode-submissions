class Solution {
    public int rob(int[] nums) {

        int len=nums.length;
        if(len==1){
            return nums[0];
        }
        int prev=nums[0];
        int prevprev=0;
        int current=0;
        for(int i=1;i<len;i++){
            current=Math.max(prevprev+nums[i],prev); //上次不rob，这次不rob
            prevprev=prev;
            prev=current;
        }
        return prev;



    }
}
