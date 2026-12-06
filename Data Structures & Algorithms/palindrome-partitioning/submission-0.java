class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> res=new ArrayList<>();
        if(s.length()==0){
            return res;
        }
        recur(s,0,new ArrayList<>(),res);
        return res;


    }

    public void recur(String s,int head,List<String> list,List<List<String>> res){
        if(head>=s.length()){
            res.add(list);
            return;
        }
        for(int i=head+1;i<s.length()+1;i++){
            if(checkPal(s.substring(head,i))==true){
                List<String> newList = new ArrayList<>(list);
                newList.add(s.substring(head,i));
                recur(s,i,newList,res);
            }
            
        }
    }

    public boolean checkPal(String sub){
        if(sub.length()==1){
            return true;
        }
        int head=0;
        int tail=sub.length()-1;
        while(head<tail){
            if(sub.charAt(head)!=sub.charAt(tail)){
                return false;
            }
            head++;
            tail--;
        }
        return true;
    }


}
