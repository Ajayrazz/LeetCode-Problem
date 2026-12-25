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
    public int goodNodes(TreeNode root) {
        if(root == null) return 0;
        int totalGoodNodes = 1;
        totalGoodNodes += dfs(root.left, root.val);
        totalGoodNodes += dfs(root.right, root.val);
        return totalGoodNodes;
    }

    //dfs function
    public int dfs(TreeNode root, int currentVal){
        if(root == null) return 0;
        int count = 0;
        if(root.val >= currentVal){
            count += 1;
            currentVal = root.val;
        }

        count += dfs(root.left, currentVal);
        count += dfs(root.right, currentVal);

        return count;
    }
}