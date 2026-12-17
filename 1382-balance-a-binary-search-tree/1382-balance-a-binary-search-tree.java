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
    List<Integer> li = new ArrayList<>();
    public List<Integer> inOrder(TreeNode root){
        if(root != null){
            inOrder(root.left);
            li.add(root.val);
            inOrder(root.right);
        }
        return li;
    }
    public TreeNode createBST(List<Integer> li, int low, int high){
        if(low > high) return null;
        int mid = (low + high)/2;
        TreeNode root = new TreeNode(li.get(mid));
        root.left = createBST(li, low, mid-1);
        root.right = createBST(li, mid+1, high);
        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        inOrder(root);
        return createBST(li, 0, li.size()-1);
    }
}