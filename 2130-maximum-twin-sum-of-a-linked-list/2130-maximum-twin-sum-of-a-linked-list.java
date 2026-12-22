/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ListNode cur = head;
        int n = 0, max = 0;

        while (cur != null) {
            n++;
            cur = cur.next;
        }

        int half = n / 2;
        ListNode right = head;
        ListNode left = null;
        right = head;

        for (int i = 0; i < half; i++) {
            ListNode temp = right.next;
            right.next = left;
            left = right;
            right = temp;
        }

        while (right != null) {
            max = Math.max(right.val + left.val, max);
            right = right.next;
            left = left.next;
        }

        return max;
    }
}