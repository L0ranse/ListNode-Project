package List; // part of the "List" package

public class ListManager {
    ListNode value; // represents the head (first node) of the list
    ListNode next;  // represents the tail (last node) of the list

    ListManager() {
        value = null; // initially, the list is empty
        next = null;
    }

    public boolean listValueCheck() {
        // checks whether the list has any element
        if (value != null)
            return true;  // list is not empty
        else
            return false; // list is empty
    }

    public void listFirstAdd(int v) {
        // adds a new node at the beginning of the list
        ListNode listNode = new ListNode(v); // create a new node with the given value
        if (listValueCheck() == true) {
            // if list is not empty
            listNode.next = value; // connect the new node to the current head
            this.value = listNode; // make the new node the new head
        } else {
            // if list is empty
            this.value = listNode; // both head
            this.next = listNode;  // and tail point to the same node
        }
    }

    public void listLastAdd(int v) {
        // adds a new node at the end of the list
        ListNode listNode = new ListNode(v); // create a new node with the given value
        if (listValueCheck() == true) {
            next.next = listNode; // link current tail to the new node
            next = listNode;      // make the new node the new tail
        } else {
            // if list is empty
            this.value = listNode; // both head
            this.next = listNode;  // and tail point to the same node
        }
    }

    public void listWrite() {
        // prints all nodes in the list
        ListNode listNode = value; // start from the head
        while (listNode != null) { // keep going until there is no next node
            System.out.print("[" + listNode.value + "]"); // print the value
            listNode = listNode.next; // move to the next node
        }
    }
}
