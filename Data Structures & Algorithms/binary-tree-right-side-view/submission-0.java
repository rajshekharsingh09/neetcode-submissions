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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root == null){
            return result;
        }

        ArrayDeque<TreeNode> arrayDeq = new ArrayDeque<>();
        arrayDeq.addLast(root);

        while(!arrayDeq.isEmpty()){
            int n = arrayDeq.size();
            for(int i=0;i<n;i++){
                TreeNode curr = arrayDeq.removeFirst();
                if(i==n-1){
                    result.add(curr.val);
                }
                if(curr.left!=null){
                    arrayDeq.addLast(curr.left);
                }
                if(curr.right!=null){
                    arrayDeq.addLast(curr.right);
                }
            }
        }
        return result;
    }
}
