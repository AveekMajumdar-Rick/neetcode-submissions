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
    public boolean hasCycle(ListNode head) {
        ListNode current = head;
        if (head == null) {
            return false;
        }
        
        Set<ListNode> set = new HashSet<>();        
         
        while (current != null)  {
            current = current.next;
            if (set.contains(current)) {
                return true;
            }
            set.add(current);
        }
        return false;
    }
}
