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

 //right child is the left child
 //left child is the right child 
 //of the same node

class Solution {

    public boolean checkSymmetry (TreeNode p, TreeNode q){
        if (p == null && q == null) return true;
        if (p == null && q!=null || p != null && q ==null) return false;
        if (p.val != q.val) return false;
        return checkSymmetry(p.left, q.right) && checkSymmetry(p.right, q.left);
    }



    public boolean isSymmetric(TreeNode root) { 
        return checkSymmetry(root.left, root.right); //given that root is not null
    }
}