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
        StringBuilder sb = new StringBuilder();
        sDfs(root,sb);
        return sb.toString();
    }

    public void sDfs(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("#").append(",");
            return;
        }
        sb.append(String.valueOf(root.val)).append(",");
        sDfs(root.left,sb);
        sDfs(root.right,sb);
    }

    // Decodes your encoded data to tree.
    int index =0;
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        TreeNode root = dDfs(arr);
        return root;
    }

    public TreeNode dDfs(String[] arr){
        String val = arr[index++];
        if(val.equals("#")){
            return null;
        }

        TreeNode root = new TreeNode(Integer.valueOf(val));
        root.left = dDfs(arr);
        root.right = dDfs(arr);
        return root;
    }
}
