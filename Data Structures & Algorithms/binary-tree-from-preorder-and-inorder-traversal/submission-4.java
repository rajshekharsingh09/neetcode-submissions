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
        int index =0;
        Map<Integer,Integer> mp = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length ==0){
            return null;
        }

        for(int i=0;i<inorder.length;i++){
            mp.put(inorder[i],i);
        }

        return dfs(preorder,0,inorder.length-1);
    }

    public TreeNode dfs(int[] preorder, int left,int right){
        if(right<left ){
            return null;
        }
        TreeNode root = new TreeNode(preorder[index++]);
        int mid = mp.get(root.val);
        root.left = dfs(preorder,left,mid-1);
        root.right = dfs(preorder,mid+1,right);

        return root;
    }
}
