class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res=new ArrayList<>();
        if(digits.length()==0){
            return res;
        }
        recur(digits,0,res,"");
        return res;


    }

    public void recur(String digits,int head,List<String> res,String s){
        if(head==digits.length()){
            res.add(s);
            return;
        }
        String[] map={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        int digit=digits.charAt(head)-'0';
        for(int i=0;i<map[digit].length();i++){
            recur(digits,head+1,res,s+map[digit].charAt(i));
        }



    }


}
