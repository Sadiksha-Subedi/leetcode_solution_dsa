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


 //similar to finding the height of the tree, just add  2 important extra lines...
class Solution {

    public int height (TreeNode root){
        if (root == null) return 1;
        int h_left; int h_right;
        h_left = height (root.left);
        if (h_left == -1) return -1;
        h_right = height (root.right);
        if (h_left == -1) return -1;
        if (Math.abs(h_left - h_right) > 1 ) return -1;
        return ((h_left > h_right) ? h_left : h_right) +1;

    }
    public boolean isBalanced(TreeNode root) {

        int height = height (root);
        if (height == -1) return false;
        return true;
    }
}