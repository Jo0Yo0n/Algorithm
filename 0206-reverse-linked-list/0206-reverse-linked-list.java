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
        return solve(head);
    }

    ListNode solve(ListNode cur) {
        if (cur == null || cur.next == null) {
            return cur;
        }
        
        ListNode head = solve(cur.next);
        cur.next.next = cur;
        cur.next = null;
        return head;
    }
}