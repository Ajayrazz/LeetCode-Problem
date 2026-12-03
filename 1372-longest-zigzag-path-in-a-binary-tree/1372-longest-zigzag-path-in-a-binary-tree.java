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
    public int maxLen = 0;
    public int longestZigZag(TreeNode root) {
        if(root == null) return 0;
        dfs(root, true, 0);
        dfs(root, false, 0);
        return maxLen;
    }

    //dfs function
    public void dfs(TreeNode root, boolean goLeft, int depth){
        if(root == null) return;
        maxLen = Math.max(maxLen, depth);
        if(goLeft){
            dfs(root.left, false, depth + 1);
            dfs(root.right, true, 1);
        }
        else {
            dfs(root.left, false, 1);
            dfs(root.right, true, depth + 1);
        }
    }
}