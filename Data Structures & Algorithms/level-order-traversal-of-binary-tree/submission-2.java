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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ls = new LinkedList<>();
        if(root == null){
            return ls;
        }
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.offerLast(root);
        while(!queue.isEmpty()){
            int n = queue.size();
            List<Integer> level = new LinkedList<>();
            for(int i =0;i<n;i++){
                TreeNode curr = queue.removeFirst();
                level.add(curr.val);
                if(curr.left!=null){
                    queue.offerLast(curr.left);
                }
                if(curr.right!=null){
                    queue.offerLast(curr.right);
                }
            }
            ls.add(level);
        }
        return ls;
    }
}
