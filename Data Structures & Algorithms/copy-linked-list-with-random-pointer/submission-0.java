/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        //create a hashmap and initial key value of Nodes are null
        Map<Node,Node> copyItem = new HashMap<>();
        copyItem.put(null, null);

        // point current node to head and perform 2 face algorithm
        Node current = head;
        //check till it reaches null
        while (current != null) {
            // create a copy node with current value
            Node copy = new Node(current.val);
            copyItem.put(current, copy); //current node will act as key and copy node is the replication of current node
            current = current.next;
        }

        current = head;
        while (current != null) {
            Node copy = copyItem.get(current); // again get the current element in copy node
            copy.next = copyItem.get(current.next); // moving each pointer from current node to copy node
            copy.random = copyItem.get(current.random); // pointing each random nodes as well
            current = current.next;
        }

        return copyItem.get(head); // return the head node

    }
}
