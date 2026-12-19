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
    public TreeNode invertTree(TreeNode root) {
        if(root == null) return null;
        TreeNode node = new TreeNode(root.val);
        traverse(root,node);
        return node;
    }
    public void traverse(TreeNode root,TreeNode node){
        if(root.left!=null){
            node.right = new TreeNode(root.left.val);
            traverse(root.left,node.right);
        }
        if(root.right!=null){
            node.left = new TreeNode(root.right.val);
            traverse(root.right,node.left);
        }
    }
}
