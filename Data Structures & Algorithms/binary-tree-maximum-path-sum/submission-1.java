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
    int best = 0;

    public int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        pathSum(root);
        return best;
    }

    int pathSum(TreeNode node) {
        if (node == null) return 0;

        int leftVal = Math.max(0, pathSum(node.left));
        int rightVal = Math.max(0, pathSum(node.right));
        int curr = leftVal + rightVal + node.val;
        
        best = Math.max(best, curr);

        return Math.max(leftVal + node.val, rightVal + node.val);
    }
}
