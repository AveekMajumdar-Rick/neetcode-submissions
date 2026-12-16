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
    public void reorderList(ListNode head) {
        if (head == null || head.next == null)
            return;
            
        ListNode p1 = head;
        ListNode p2 = head;
        // move the pointer till middle
        while (p2.next != null && p2.next.next != null) {
            p1 = p1.next;
            p2 = p2.next.next;
        }

        // from the middle element do the reverse
        ListNode mid = p1;
        ListNode currentMid = p1.next;
        while (currentMid.next != null) {
            ListNode current = currentMid.next;
            currentMid.next = current.next;
            current.next = mid.next;
            mid.next = current;
        }

        //perform reordering of list
        p1 = head;
        p2 = mid.next;
        while (p1 != mid) {
            mid.next = p2.next;
            p2.next = p1.next;
            p1.next = p2;
            p1 = p2.next;
            p2 = mid.next;
        }



    }
}
