class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        return recur(nums,new ArrayList<>(),new ArrayList<>(),0);
    }

    public List<List<Integer>> recur(int[] nums,List<List<Integer>> res,List<Integer> list, int start){
        
        if(start>=nums.length){
            res.add(list);
            return res;
        }
        List<Integer> tempList =new ArrayList<>(list);
        // without start
        res=recur(nums,res,tempList,start+1);

        // with start
        tempList =new ArrayList<>(list);
        tempList.add(nums[start]);
        res=recur(nums,res,tempList,start+1);
        return res;
    }
}
