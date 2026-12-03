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
        return dfs(root,root.val);
    }
    public int dfs(TreeNode node, int Maxsofar){
        if(node == null) return 0;
        int count = (node.val>=Maxsofar) ? 1:0;
        int newMax = Math.max(Maxsofar, node.val);
        count += dfs(node.left, newMax);
        count += dfs(node.right,newMax);
        return count;
    }
}