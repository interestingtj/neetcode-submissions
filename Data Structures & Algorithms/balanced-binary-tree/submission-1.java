/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }
        int[] res=travel(root,0);
        return res[0]==1;
    }
    public int[] travel(TreeNode root, int height){
        if(root==null){
            return new int[]{1,height};
        }
        int[] left=travel(root.left,height+1);
        int[] right=travel(root.right,height+1);
        if(left[0]==0||right[0]==0){
            return new int[]{0,0};
        }
        else if(Math.abs(left[1]-right[1])>1){
            return new int[]{0,0};
        }
        return new int[]{1,Math.max(left[1],right[1])};
    }
}
