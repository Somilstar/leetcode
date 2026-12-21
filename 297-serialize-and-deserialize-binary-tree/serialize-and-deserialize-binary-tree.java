/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // ---------- SERIALIZE ----------
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(root, sb);
        return sb.toString();
    }

    // Preorder: Node → Left → Right, writing "N" for nulls
    private void buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("N,");
            return;
        }
        sb.append(node.val).append(",");
        buildString(node.left, sb);
        buildString(node.right, sb);
    }

    // ---------- DESERIALIZE ----------
    private int index;  // shared pointer into the values

    public TreeNode deserialize(String data) {
        String[] values = data.split(",");
        index = 0;
        return buildTree(values);
    }

    // Reads values in the SAME preorder they were written in
    private TreeNode buildTree(String[] values) {
        String val = values[index];
        index++;

        if (val.equals("N")) {
            return null;            // empty spot
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(values);   // left first (same order as serialize)
        node.right = buildTree(values);
        return node;
    }
}