class KthLargest {

    PriorityQueue<Integer> heap = new PriorityQueue<>();
    int k=0;

    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int n:nums){
            heap.add(n);
        }
        int len=nums.length;
        for(int i=0;i<len-k;i++){
            heap.poll();
        }


    }
    
    public int add(int val) {
        if(heap.size()<k){
            heap.add(val);
            return heap.peek();
        }
        if(val<heap.peek()){
            return heap.peek();
        }
        else{
            heap.add(val);
            heap.poll();
            return heap.peek();
        }
    }
}
