class Solution {
    public int countComponents(int n, int[][] edges) {
        Set<Integer> set=new HashSet<>();
        Map<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            if(!map.containsKey(a)){
                map.put(a,new ArrayList<>());
            }
            if(!map.containsKey(b)){
                map.put(b,new ArrayList<>());
            }
            map.get(a).add(b);
            map.get(b).add(a);
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(!set.contains(i)){
                findConnect(map,set,i);
                count++;
            }
        }
        return count;


    }
    public void findConnect(Map<Integer,List<Integer>> map,Set<Integer> set,int num){
        if(!map.containsKey(num)){
            return;
        }
        for(int a:map.get(num)){
            if(!set.contains(a)){
                set.add(a);
                findConnect(map,set,a);
            }
            
        }
    }
}
