class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        res.add(new ArrayList<>());
        sub(nums,new ArrayList<>(),res,0);
        return res;
    }
    public void sub(int[] nums,List<Integer> list,List<List<Integer>> res,int index){
        if(index>nums.length-1){
            return;
        }
        //add
        List<Integer> newList=new ArrayList<>(list);
        newList.add(nums[index]);
        res.add(newList);
        sub(nums,newList,res,index+1);
        //not add
        while(index<nums.length-1&&nums[index]==nums[index+1]){
            index++;
        }
        sub(nums,list,res,index+1);
    }
}
