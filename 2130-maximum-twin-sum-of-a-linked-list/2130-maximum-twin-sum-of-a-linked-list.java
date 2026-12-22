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
        ListNode pointer = head;
        int n = 0, max = 0;

        while (pointer != null) {
            n++;
            pointer = pointer.next;
        }

        int half = n / 2;
        int i = 0;
        ListNode reverse = null;
        pointer = head;
        while (pointer != null) {
            if (i < half) {
                ListNode temp = pointer.next;
                pointer.next = reverse;
                reverse = pointer;
                pointer = temp;
                i++;
                continue;
            }

            max = Math.max(pointer.val + reverse.val, max);
            pointer = pointer.next;
            reverse = reverse.next;
            i++;
        }

        return max;
    }
}