class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
        for(int n:stones){
            heap.add(n);
        }
        while(heap.size()>1){
            int x=heap.poll();
            int y=heap.poll();
            if(x!=y){
                heap.add(Math.abs(x-y));
            }
        }
        if(heap.size()>0){
            return heap.poll();
        }
        return 0;
    }
}
