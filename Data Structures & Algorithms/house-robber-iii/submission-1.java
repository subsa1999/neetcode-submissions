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
    private Map<TreeNode, Integer> memo1;
    private Map<TreeNode, Integer> memo2;

    public int rob(TreeNode root) {
        memo1 = new HashMap<>();
        memo2 = new HashMap<>();
        return rob(root, false);
    }

    int rob(TreeNode node, boolean prevTaken) {
        if (node == null) return 0;
        if (prevTaken) {
            if (memo1.containsKey(node)) return memo1.get(node);

            memo1.put(node, rob(node.left, false) + rob(node.right, false));
            return memo1.get(node);
        } else {
            if (memo2.containsKey(node)) return memo2.get(node);

            memo2.put(node,
                Math.max(
                    node.val + rob(node.left, true) + rob(node.right, true),
                    rob(node.left, false) + rob(node.right, false)
            ));

            return memo2.get(node);
        }
    }
}