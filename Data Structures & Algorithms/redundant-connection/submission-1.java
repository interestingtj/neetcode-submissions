class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        int[] parent=new int[n+1];
        for(int i=0;i<n;i++){
            parent[i+1]=i+1;
        }
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            int root1=findParent(parent,a);
            int root2=findParent(parent,b);
            if(root1==root2){
                return edges[i];
            }
            else{
                parent[root1]=root2;
            }
        }
        return edges[0];
    }
    public int findParent(int[] parent,int node){
        if(parent[node]!=node){
            return findParent(parent,parent[node]);
        }
        return node;
    }
}
