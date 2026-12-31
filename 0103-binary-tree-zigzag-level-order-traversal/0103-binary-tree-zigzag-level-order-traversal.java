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

 //it is easier to use a for loop inside for this question 
 
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) { 
        List <List <Integer>> res = new ArrayList <>();
        Queue <TreeNode> q = new ArrayDeque <>();
        if (root == null) return res;
        q.add(root);                      
        int leftToRight = 1;                           

        while (!q.isEmpty()){
            int levelSize = q.size();
            Integer [] arr = new Integer [levelSize];
            int last = levelSize-1;
            int first = 0;
        

        while (levelSize != 0){
            TreeNode temp = q.peek();
            if (temp.left != null ) q.add(temp.left);
            if (temp.right != null ) q.add(temp.right);
            q.poll();

            if (leftToRight == 1 ){
                arr[first] = temp.val;
                first ++;
            }
            else {
                arr[last] = temp.val;
                last--;
            }
            levelSize--;
            
        }
        res.add(Arrays.asList(arr));
        leftToRight = 1 - leftToRight;
        }
    return res;
        
    }
}