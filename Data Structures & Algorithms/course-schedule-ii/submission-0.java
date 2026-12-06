class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer,HashSet<Integer>> map=new HashMap<>();
        int[] numRequire=new int[numCourses];

        //add prerequisites 
        for(int[] a:prerequisites){
            int x=a[0];
            int y=a[1];
            if(!map.containsKey(x)){
                map.put(x,new HashSet<>());
            }
            map.get(x).add(y);
            numRequire[x]++;
        }
        //result
        int[] res=new int[numCourses];
        int count=0;
        Queue<Integer> queue=new LinkedList<>();
        // for(int i=0;i<numCourses;i++){
        //     if(!map.containsKey(i)){
        //         res[count]=i;
        //         removeNum(i,map);
        //         if(map.get(i).size()==0){

        //         }
        //     }
        // }
        for(int i=0;i<numCourses;i++){
            if(numRequire[i]==0){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            int a=queue.poll();
            res[count]=a;
            count++;
            for(int b:map.keySet()){
                if(map.get(b).contains(a)){
                    numRequire[b]--;
                    if(numRequire[b]==0){
                        queue.offer(b);
                    }
                }
                
            }
        }
        if(count<numCourses){
            return new int[0];
        }
        return res;
         
    }

}
