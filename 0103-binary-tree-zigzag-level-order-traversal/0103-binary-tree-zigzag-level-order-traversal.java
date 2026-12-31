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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List <List<Integer>> res = new ArrayList <>();
        Queue <TreeNode> q  = new ArrayDeque<>();
        if (root == null) return res;
        q.add(root);
        boolean leftToRight = true;

        while (!q.isEmpty()){
            int levelSize = q.size();
            Integer [] arr = new Integer [levelSize];
            
            for (int i = 0; i < levelSize; i++){
                TreeNode temp = q.poll();
                if (temp.left != null) q.add(temp.left);
                if (temp.right != null ) q.add(temp.right);

                int index = leftToRight ? i : levelSize-1-i;
                arr[index] = temp.val;
            }

            res.add(Arrays.asList(arr));
            leftToRight =! leftToRight;
        }
        return res;
    }
}