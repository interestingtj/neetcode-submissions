class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<prerequisites.length;i++){
            int x=prerequisites[i][0];
            int y=prerequisites[i][1];
            if(!map.containsKey(x)){
                map.put(x,new ArrayList<>());
            }
            map.get(x).add(y);
        }
        for(int i=0;i<numCourses;i++){
            if(map.containsKey(i)){
                if(!finish(map,new HashSet<>(),i)){
                    return false;
                }
            }
        }
        return true;


    }
    public boolean finish(Map<Integer,List<Integer>> map,Set<Integer> set,int num){
        if(set.contains(num)){
            return false;
        }
        if(!map.containsKey(num)){
            return true;
        }
        Set<Integer> newSet=new HashSet<>(set);
        newSet.add(num);
        for(int i:map.get(num)){

            if(!finish(map,newSet,i)){
                return false;
            }
        }
        return true;
    }
}
