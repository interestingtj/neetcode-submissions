class MedianFinder {
    List<Integer> list;

    public MedianFinder() {
        list=new ArrayList<>();
    }
    
    public void addNum(int num) {
        if(list.size()==0){
            list.add(num);
            return;
        }
        int right=list.size()-1;
        int left=0;
        if(list.get(left)>num){
            list.add(0,num);
            return;
        }
        if(list.get(right)<num){
            list.add(num);
            return;
        }
        while(right-left>1){
            int mid=(left+right)/2;
            if(list.get(mid)==num){
                break;
            }
            if(list.get(mid)<num){
                left=mid;
            }
            else{
                right=mid;
            }
        }
        list.add((left+right)/2+1,num);
    }
    
    public double findMedian() {
        if(list.size()==1){
            return list.get(0);
        }
        if(list.size()%2!=0){
            return (double)list.get(list.size()/2);
        }
        else{
            return ((double)list.get(list.size()/2)+(double)list.get(list.size()/2-1))/2;
        }
        
    }
}
