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
    public ListNode reverseList(ListNode head) {
        return solve(null, head);
    }

    ListNode solve(ListNode prev, ListNode cur) {
        if (cur == null) {
            return prev;
        }
        ListNode start = solve(cur, cur.next);
        cur.next = prev;
        return start;
    }
}