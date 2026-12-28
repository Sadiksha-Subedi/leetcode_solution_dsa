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
    public int maxDepth(TreeNode root) {
        int h_max = 0;
        if (root == null) return h_max; 
        
        int h_left = maxDepth(root.left);
        int h_right = maxDepth(root.right);
        
        h_max = (h_left > h_right ) ?  h_left : h_right;
        return h_max +1;
        
    }
}