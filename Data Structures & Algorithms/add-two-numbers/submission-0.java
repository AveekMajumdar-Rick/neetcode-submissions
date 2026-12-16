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
        // initialize a dummy Node 
        ListNode dummy = new ListNode();
        ListNode current = dummy;

        if (l1 == null && l2 == null) {
            return dummy;
        }

        // initialize carry value as 0
        int carry = 0;
        //check for l1, l2, carry
        while (l1 != null || l2 != null || carry != 0) {
            // get variables
            int v1 = (l1 != null) ? l1.val : 0;
            int v2 = (l2 != null) ? l2.val : 0;
            // calculate the value (summation)
            int value = v1 + v2 + carry;
            // getting carry forward if exists
            carry = value / 10;
            // update value variable
            value = value % 10;
            // store in current's next node
            current.next = new ListNode(value);

            current  = current.next;
            l1 = (l1 != null) ? l1.next : null;
            l2 = (l2 != null) ? l2.next : null;

        }
        return dummy.next;
    }
}
