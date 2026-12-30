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
    int count;

    public int goodNodes(TreeNode root) {
        findGoodNodes(root.val, root);

        return count;
    }

    void findGoodNodes(int max, TreeNode node) {
        if (node == null) {
            return;
        }

        if (max <= node.val) {
            count++;
            max = node.val;
        }

        findGoodNodes(max, node.left);
        findGoodNodes(max, node.right);
    }
}