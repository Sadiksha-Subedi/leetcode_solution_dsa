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
    boolean flag = false;
    public void traversal (TreeNode root, TreeNode subRoot){
        if (root == null) return ;
        if (flag == true) return ;

        if (root.val == subRoot.val)  //subroot and root have 1 or more nodes
        flag = check(root, subRoot);

        traversal (root.left, subRoot);
        traversal (root.right, subRoot);
        return ;

    }


    public boolean check(TreeNode p, TreeNode q){

        if (p == null && q == null) return true;
        if (p != null && q == null ||q != null && p == null) return false;
        if (p.val != q.val) return false;

        return check(p.left, q.left) && check(p.right, q.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        traversal(root, subRoot);
        return flag;
       
    }
}