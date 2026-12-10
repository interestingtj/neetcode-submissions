class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        int count=0;
        PriorityQueue<int[]> heap=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        int freq=0;

        for(int i=0;i<nums.length;i++){
            freq++;

            if(i==nums.length-1||nums[i+1]!=nums[i]){
                //to heap
                if(count==k){
                    if(heap.peek()[0]>=freq){
                        freq=0;
                        continue;
                    }
                    else{
                        heap.poll();
                        count--;
                    }
                }
                heap.offer(new int[]{freq,nums[i]});
                count++;
                freq=0;
            }
        }
        int[] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=heap.poll()[1];
        }
        return res;
    }
}
