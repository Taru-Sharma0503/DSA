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
class BSTIterator {
    List<Integer> list=new ArrayList<>();
    int idx=-1;

    public BSTIterator(TreeNode root) {
        inorder(root);
    }

    public void inorder(TreeNode node){
        if(node==null) return;
        inorder(node.left);
        list.add(node.val);
        inorder(node.right);
    }
    
    public int next() {
        idx++;
        return list.get(idx);
    }
    
    public boolean hasNext() {
        return idx+1<list.size();
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */