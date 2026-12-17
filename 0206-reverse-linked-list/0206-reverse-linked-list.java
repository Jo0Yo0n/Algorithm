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
    ListNode answer;

    public ListNode reverseList(ListNode head) {
        solve(null, head);

        return answer;
    }

    void solve(ListNode prev, ListNode cur) {
        if (cur == null) {
            answer = prev;
            return;
        }
        solve(cur, cur.next);
        cur.next = prev;
    }
}