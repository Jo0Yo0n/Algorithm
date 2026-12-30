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
        return findGoodNodes(root.val, root);
    }

    int findGoodNodes(int max, TreeNode node) {
        if (node == null) {
            return 0;
        }

        int good = 0;
        if (max <= node.val) {
            good = 1;
            max = node.val;
        }

        return good + findGoodNodes(max, node.left) + findGoodNodes(max, node.right);
    }
}