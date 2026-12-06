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
        int[] start=new int[intervals.size()];
        int[] end=new int[intervals.size()];
        int count=0;
        for(Interval i:intervals){
            start[count]=i.start;
            end[count]=i.end;
            count++;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int n2=0;
        int n1=0;
        int res=0;
        int num=0;
        //start中的一个时间代表有一个会开始了
        //end中的一个时间代表有一个会结束了
        while(n1<intervals.size()&&n2<intervals.size()){
            if(start[n1]<end[n2]){
                num++;
                n1++;
            }
            else{
                num--;
                n2++;
            }
            res=Math.max(res,num);
        }
        return res;
    }
}
