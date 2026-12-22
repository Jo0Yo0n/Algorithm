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

        int[] sum = new int[n / 2];
        Arrays.fill(sum, 0);
        int i = 0;
        pointer = head;
        while (pointer != null) {
            int t = i < n / 2 ? i : n - 1 - i;
            sum[t] += pointer.val;
            max = Math.max(max, sum[t]);

            i++;
            pointer = pointer.next;
        }

        return max;
    }
}