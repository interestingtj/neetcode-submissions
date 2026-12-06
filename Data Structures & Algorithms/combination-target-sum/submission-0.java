class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        combine(nums,target,res,new ArrayList<>(),0,0);
        return res;
    }

    private void combine(int[] nums, int target,List<List<Integer>> res
                        , List<Integer> list, int sum,int start){
        if(sum>target){
            return;
        }
        else if(sum==target){
            res.add(list);
            return;
        }
        for(int i=start;i<nums.length;i++){
            int n=nums[i];
            List<Integer> tempList=new ArrayList<>(list);
            tempList.add(n);
            combine(nums,target,res,tempList,sum+n,i);
        }

    }
}
