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
    public int height(TreeNode root, int[] max){
        if (root == null) return 0;
        int h_left = height(root.left , max);
        int h_right = height(root.right, max);
        max[0] = Math.max (max[0], h_left + h_right);
        return 1 + Math.max (h_left, h_right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];
        int h = height (root, diameter);
        return diameter[0];
    }
}