import java.util.LinkedList; // for using LinkedList structure

public class MainClass {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<Integer>(); // create an empty list

        list.add(5);        // add 5 → [5]
        list.add(0, 6);     // insert 6 at index 0 → [6, 5]
        list.addFirst(2);   // add 2 to the front → [2, 6, 5]
        list.addLast(12);   // add 12 to the end → [2, 6, 5, 12]
        list.remove(2);     // remove element at index 2 → removes 5 → [2, 6, 12]

        // list.remove(1);       // would remove element at index 1 (6)
        // list.removeLast();    // would remove the last element (12)

        System.out.println(list.getFirst()); // prints first element → 2
        System.out.println(list.getLast());  // prints last element → 12

        // list.clear(); // would remove all elements in the list

        System.out.println("List length: " + list.stream().count()); 
        // prints element count using stream (same as list.size())

        boolean contains = list.contains(5); // check if list contains 5
        System.out.println(contains);        // prints false

        int size = list.size();              // number of elements in the list
        System.out.println(size);            // prints 3
    }
}
