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
    int max = Integer.MIN_VALUE;
    int count;
    public int goodNodes(TreeNode root) {
        count=0;
        return dfs(root, max);
    }

    public int dfs(TreeNode root, int max){
        if(root==null ){
            return count;
        }

        if(max<=root.val){
            count++;
        }
        max = Math.max(root.val,max);

        int left = dfs(root.left,max);
        int right = dfs(root.right,max);
        return count;
    }
}
