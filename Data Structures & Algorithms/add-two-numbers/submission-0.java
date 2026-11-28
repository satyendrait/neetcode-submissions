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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode curr = null;
        while (l1 != null || l2 != null) {
            ListNode n = null;
            ListNode n2 = null;
            int sum;
            if (l1 != null && l2 != null) {
                sum = l1.val + l2.val;
                l1 = l1.next;
                l2 = l2.next;
            } else if (l1 != null) {
                sum = l1.val;
                l1 = l1.next;
            } else {
                sum = l2.val;
                l2 = l2.next;
            }
            if (sum < 10) {
                n = new ListNode(sum);
            } else {
                n2 = new ListNode(1);
                n = new ListNode(sum % 10);
            }
            if (head == null) {
                head = n;
                curr = n;
                if (n2 != null) {
                    curr.next = n2;
                    curr = n2;
                }
            } else {
                curr.next = n;
                curr = n;
                if (n2 != null) {
                    curr.next = n2;
                    curr = n2;
                }
            }
        }
        return head;
    }
}
