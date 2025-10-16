package List; // belongs to the "List" package

public class Employee {

    public static void main(String[] args) {
        ListManager listManager = new ListManager(); // create a new ListManager instance

        listManager.listFirstAdd(120); // add 120 to the beginning
        listManager.listLastAdd(230);  // add 230 to the end
        listManager.listFirstAdd(12);  // add 12 to the beginning
        listManager.listFirstAdd(89);  // add 89 to the beginning
        listManager.listWrite();       // print current list
        listManager.listLastAdd(456);  // add 456 to the end
        listManager.listLastAdd(567);  // add 567 to the end
        listManager.listFirstAdd(67);  // add 67 to the beginning

        System.out.println("");        // print an empty line for spacing
        listManager.listWrite();       // print the updated list

        ListNode list = new ListNode();      // create an empty node
        ListNode list2 = new ListNode(23);   // create a node with value 23
    }
}
