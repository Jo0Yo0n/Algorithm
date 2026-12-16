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
    public ListNode deleteMiddle(ListNode head) {
        ListNode pointer = head;
        int n = 0;

        while (pointer != null) {
            n++;
            pointer = pointer.next;
        }

        int middle = (int)Math.floor(n / 2);
        int i = 0;
        pointer = head;
        while (i < middle - 1) {
            pointer = pointer.next;
            i++;
        }

        if (pointer.next != null) {
            pointer.next = pointer.next.next;
        } else {
            head = null;
        }

        return head;
    }
}