class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer> map=new HashMap<>();
        for(char c:tasks){
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                map.put(c,map.get(c)+1);
            }
        }
        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:map.values()){
            heap.add(i);
        }
        Queue<int[]> queue=new LinkedList<>();
        int count=0;
        while(!queue.isEmpty()||!heap.isEmpty()){
            count++;
            while(!queue.isEmpty()&&queue.peek()[1]<=count){
                heap.add(queue.poll()[0]);
            }
            if(!heap.isEmpty()){
                int a=heap.poll();
                if(a-1>0){
                    queue.add(new int[]{a-1,count+n+1});
                }
            }

        }
        return count;
    }
}
