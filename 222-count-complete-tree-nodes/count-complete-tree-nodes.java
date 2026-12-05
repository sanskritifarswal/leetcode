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
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = getLeftDepth(root.left);
        int rightDepth = getLeftDepth(root.right);

        if (leftDepth == rightDepth) {
            // Root (1) + full left subtree ((1 << leftDepth) - 1) = (1 << leftDepth)
            return (1 << leftDepth) + countNodes(root.right);
        } else {
            // Root (1) + full right subtree ((1 << rightDepth) - 1) = (1 << rightDepth)
            return (1 << rightDepth) + countNodes(root.left);
        }
    }

    private int getLeftDepth(TreeNode node) {
        int depth = 0;
        while (node != null) {
            depth++;
            node = node.left;
        }
        return depth;
    }
}