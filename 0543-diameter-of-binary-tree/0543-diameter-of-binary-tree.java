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
    int max = 0; //max is declared outside so all the methods inside the solution can access it
    public int height(TreeNode root ){
        if (root == null) return 0;
        int h_left = height(root.left);
        int h_right = height(root.right);
        max = Math.max (max, h_left + h_right);
        return 1 + Math.max (h_left, h_right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        int h = height (root);
        return max;
    }
}