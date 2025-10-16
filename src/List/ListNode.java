package List; // belongs to the "List" package

public class ListNode {
    int value;       // data stored in this node (e.g., 12, 89, 230, etc.)
    ListNode next;   // reference to the next node in the list

    public ListNode() {
        // no-argument constructor (creates an empty node)
        this.value = -1;    // default value (represents an empty or uninitialized node)
        this.next = null;   // no next node yet
    }

    public ListNode(int value) {
        // constructor with a value parameter
        this.value = value; // assign value to this node
        this.next = null;   // by default, not connected to any next node
    }
}
