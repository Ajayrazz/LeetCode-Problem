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
    public List<Integer> rightSideView(TreeNode root) {
        if(root == null) return new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        Helper(root, result, 0);
        return result;
    }

    //Helper Function
    public void Helper(TreeNode root, List<Integer> result, int level){
        if(root == null) return;
        if(result.size() == level){
            result.add(root.val);
        }

        Helper(root.right, result, level + 1);
        Helper(root.left, result, level + 1);
    }
}