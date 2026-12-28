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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue <TreeNode> q = new ArrayDeque<>();
        if (root == null) return res;
        q.add(root);
        while (!q.isEmpty()){
            List <Integer> arr = new ArrayList<>();
            int levelSize = q.size();
            while (levelSize != 0){
                TreeNode temp =  q.peek();
                q.poll();
                arr.add(temp.val);
                if (temp.left != null) q.add(temp.left);
                if (temp.right != null) q.add(temp.right);
                levelSize--;
            }
            res.add(arr);
        }
        return res;
    }
}