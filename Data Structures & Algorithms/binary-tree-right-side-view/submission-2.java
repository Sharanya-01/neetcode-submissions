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
        List<Integer> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if(root == null) {
            return res;
        }
        
        q.add(root);

        while(!q.isEmpty()) {
            TreeNode rightSide = null;
            int n = q.size();

            while(n-- > 0) {
                TreeNode node = q.poll();
                if(node != null) {
                    rightSide = node;
                    q.offer(node.left);
                    q.offer(node.right);
                }
            }

            if(rightSide != null) {
                res.add(rightSide.val);
            }
        }
        return res;
        
    }
}
