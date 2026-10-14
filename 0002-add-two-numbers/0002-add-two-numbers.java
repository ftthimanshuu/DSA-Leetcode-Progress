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
        ListNode result = new ListNode(0);
        ListNode temp = result;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int a = 0;
            if (l1 != null && l2 != null) {
                a = l1.val + l2.val + carry;
                l1 = l1.next;
                l2 = l2.next;
            } else if (l1 != null) {
                a = l1.val + carry;
                l1 = l1.next;
            } else if (l2 != null) {
                a = l2.val + carry;
                l2 = l2.next;
            } else if (carry != 0) {
                a = carry;
            }

            carry = a / 10;

            result.next = new ListNode(a % 10);
            result = result.next;
            
        }

        return temp.next;

    }
}