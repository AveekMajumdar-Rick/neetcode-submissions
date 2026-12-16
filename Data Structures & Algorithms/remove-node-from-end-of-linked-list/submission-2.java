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
        
        if (head == null) {
            return null;
        } 

        //step 1 take a dummy node
        ListNode dummy = new ListNode(0, head);
        // left pointer
        ListNode left = dummy;
        // right pointer
        ListNode right = head;

        // iterate the right node till it reaches the right point to delete
        while (n > 0) {
            right = right.next;
            n--;
        }

        // check condition is there still value of right node is not null
        // move the right node till null and o=move left node accordingly
        while (right != null) {
            right = right.next;
            left = left.next;
        }
        //poiniting the left.next with the other node and delete the node pointing with value of n 
        left.next = left.next.next;

        // return the head node
        return dummy.next;

    }
}
