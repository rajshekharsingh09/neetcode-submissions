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
    int result=-1;
    int index =-1;
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> ls = new ArrayList<>();
        dfs(root,k,ls);
        return ls.get(k-1);
    }

    public void dfs(TreeNode root, int k,List<Integer> ls){
       if(root == null){
        return;
       }
       if(ls.size()>k){
        return;
       }
       dfs(root.left,k,ls);
       ls.add(root.val);
       dfs(root.right,k,ls);
    }
}
