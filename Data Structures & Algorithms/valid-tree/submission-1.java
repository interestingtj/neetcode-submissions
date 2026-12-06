class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        int[][] connect=new int[n][n];
        for(int i=0;i<edges.length;i++){
            connect[edges[i][0]][edges[i][1]]=1;
            connect[edges[i][1]][edges[i][0]]=1;
        }
        Set<Integer> set=new HashSet<>();
        set.add(0);
        boolean res = valid(connect,set,n,0);
        return res && set.size() == n;
    }
    public boolean valid(int[][] connect,Set<Integer> set,int n,int current){

        boolean res=true;
        for(int i=0;i<n;i++){
            if(connect[current][i]==0){
                continue;
            }
            connect[i][current]=0;
            connect[current][i]=0;
            if(set.contains(i)){
                return false;
            }
            else{
                set.add(i);
                res=res&&valid(connect,set,n,i);
                //set.remove(i);
            }
        }
        return res;
    }


}
