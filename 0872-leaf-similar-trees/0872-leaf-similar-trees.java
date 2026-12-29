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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        Queue<Integer> queue = new ArrayDeque<>();
        Deque<TreeNode> stack = new ArrayDeque<>();

        stack.push(root1);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();

            if (cur.left == null && cur.right == null) {
                queue.offer(cur.val);
                continue;
            }

            if (cur.right != null) {
                stack.push(cur.right);
            }
            if (cur.left != null) {
                stack.push(cur.left);
            }
        }

        stack.push(root2);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();

            if (cur.left == null && cur.right == null) {
                Integer q = queue.poll();
                if (q == null || q != cur.val) {
                    return false;
                }
                continue;
            }

            if (cur.right != null) {
                stack.push(cur.right);
            }
            if (cur.left != null) {
                stack.push(cur.left);
            }
        }

        return queue.isEmpty();
    }
}