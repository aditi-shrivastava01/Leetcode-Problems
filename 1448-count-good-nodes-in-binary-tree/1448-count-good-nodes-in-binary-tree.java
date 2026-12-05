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
 */ //* har level mai jitne X node se max hai usko count ktna hai*//
class Solution { //DFS approach
    int count = 0;
    public int goodNodes(TreeNode root) {
        CountGoodNodes(root, root.val);
        return count;
    }
    public void CountGoodNodes(TreeNode root, int Currmax){
        if(root == null) return;
        if( root.val >= Currmax){
            count++;
            Currmax = root.val;
        }
        CountGoodNodes(root.left, Currmax);
        CountGoodNodes(root.right, Currmax);
    }
}