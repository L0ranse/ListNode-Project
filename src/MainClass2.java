import java.util.Collections; // provides sorting utilities
import java.util.LinkedList;

public class MainClass2 {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<Integer>(); // new LinkedList

        // add several integers
        list.add(327);
        list.add(6);
        list.add(123);
        list.add(31);
        list.add(854);
        list.add(600);
        list.add(788);
        list.add(100);

        // print the list before sorting
        list.forEach(i -> System.out.print("[" + i + "]" + "-"));

        Collections.sort(list); // sort ascending

        System.out.println();
        list.forEach(i -> System.out.print("[" + i + "]" + "-")); // print sorted list

        // remove operations
        list.removeLast();  // remove last element
        list.removeFirst(); // remove first element
        list.remove(2);     // remove element at index 2

        System.out.println();
        list.forEach(i -> System.out.print("[" + i + "]" + "-")); // print final list
    }
}
