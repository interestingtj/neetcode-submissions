/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null||node.neighbors==null){
            return node;
        }
        Node newNode=new Node();
        clone(node,newNode,new HashMap<>());
        return newNode;
    }

    public void clone(Node origin, Node newNode,Map<Integer,Node> map){
        newNode.val=origin.val;
        ArrayList<Node> list=new ArrayList<>();
        for(Node n:origin.neighbors){
            if(!map.containsKey(n.val)){
                Node nextNode=new Node();
                map.put(n.val,nextNode);
                clone(n,nextNode,map);
            }
            list.add(map.get(n.val));

        }
        newNode.neighbors=list;
    }
}