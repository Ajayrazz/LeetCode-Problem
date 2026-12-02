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
class CBTInserter {
    public Queue<TreeNode> queue;
    public TreeNode root;

    public CBTInserter(TreeNode root) {
        this.queue = new LinkedList<>();
        this.root = root;

        Queue<TreeNode> bfs = new LinkedList<>();
        bfs.add(root);

        while(!bfs.isEmpty()){
            TreeNode current = bfs.poll();
            if(current.left == null || current.right == null){
                queue.add(current);
            }

            if(current.left != null){
                bfs.add(current.left);
            }

            if(current.right != null){
                bfs.add(current.right);
            }
        }
    }
    
    public int insert(int val) {
        TreeNode newNode = new TreeNode(val);
        TreeNode current = queue.peek();

        if(current.left == null){
            current.left = newNode;
        }
        else {
            current.right = newNode;
            queue.poll();
        }

        queue.add(newNode);
        return current.val;
    }
    
    public TreeNode get_root() {
        return root;
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter obj = new CBTInserter(root);
 * int param_1 = obj.insert(val);
 * TreeNode param_2 = obj.get_root();
 */