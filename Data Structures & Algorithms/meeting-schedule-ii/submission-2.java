/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a,b)->Integer.compare(a.start,b.start));
        PriorityQueue<Interval> heap=new PriorityQueue<>((a,b)->Integer.compare(a.end,b.end));
        int res=0;
        int count=0;
        for(int i=0;i<intervals.size();i++){
            Interval inter=intervals.get(i);
            if(heap.isEmpty()){
                heap.offer(inter);
                count++;
            }
            else{
                while(!heap.isEmpty()&&heap.peek().end<=inter.start){
                    heap.poll();
                    count--;
                }
                heap.offer(inter);
                count++;
            }
            res=Math.max(res,count);
        }
        return res;
    }
}
