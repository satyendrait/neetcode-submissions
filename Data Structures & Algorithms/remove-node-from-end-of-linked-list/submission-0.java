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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        Stack<ListNode> nodes = new Stack();
        ListNode curr = head;
        while (curr != null) {
            nodes.push(curr);
            curr = curr.next;
        }
        while (!nodes.isEmpty()) {
            if (nodes.size() == n) {
                ListNode pre = nodes.pop();
                ListNode re = pre.next;
                if (re != null) {
                    pre.next = re.next;
                } else {
                    head = null;
                }

                break;
            }
            nodes.pop();
        }
        return head;
    }
}
