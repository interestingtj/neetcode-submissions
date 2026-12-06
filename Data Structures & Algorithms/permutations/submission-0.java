class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        permutation(nums,new ArrayList<>(),res,new HashSet<>());
        return res;

    }

    public void permutation(int[] nums,List<Integer> list,List<List<Integer>> res,Set<Integer> set){
        if(list.size()==nums.length){
            res.add(list);
            return;
        }
        for(int i:nums){
            if(set.contains(i)){
                continue;
            }
            List<Integer> new_list= new ArrayList<Integer>(list);
            new_list.add(i);
            Set<Integer> new_set=new HashSet<>(set);
            new_set.add(i);
            permutation(nums,new_list,res,new_set);
        }

    }
}
