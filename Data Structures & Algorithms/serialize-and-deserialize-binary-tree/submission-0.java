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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuffer sb = new StringBuffer();
        Sdfs(root,sb);
        return sb.toString();
    }

    public void Sdfs(TreeNode root, StringBuffer sb){
        if(root == null){
            sb.append('#').append(',');
            return;
        }
        sb.append(root.val).append(',');
        Sdfs(root.left,sb);
        Sdfs(root.right,sb);
    }

    // Decodes your encoded data to tree.
    int index ;
    public TreeNode deserialize(String data) {
        index = 0;
        String[] arr = data.split(",");
        TreeNode result = dDfs(arr);
        return result;
    }

    public TreeNode dDfs(String[] arr){
        String val  = arr[index++];
        if(val.equals("#")){
            return null; 
        }
        TreeNode root = new TreeNode(Integer.valueOf(val));
        root.left = dDfs(arr);
        root.right = dDfs(arr);
        return root;
    }
}
