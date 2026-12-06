class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res=new ArrayList<>();
        recur(candidates,target,new ArrayList<>(),res,0,0);
        return res;
    }
    public void recur(int[] candidates, int target,
        List<Integer> list,List<List<Integer>> res,int index, int sum){
        if(sum==target){
            res.add(list);
            return;
        }
        else if(sum>target||index>(candidates.length-1)){
            return;
        }

        //add index
        List<Integer> new_list=new ArrayList(list);
        new_list.add(candidates[index]);
        recur(candidates,target,new_list,res,index+1,sum+candidates[index]);
        
        //not add index
        while(index<(candidates.length-1)&&candidates[index]==candidates[index+1]){
            index++;
        }
        recur(candidates,target,new ArrayList<>(list),res,index+1,sum);

    }
}
