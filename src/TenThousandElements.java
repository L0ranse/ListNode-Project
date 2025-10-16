import java.util.Arrays; // for sorting arrays
import java.util.Random; // for generating random numbers

public class TenThousandElements {

    public static void main(String[] args) {
        int[] elements = new int[10000]; // array with 10,000 integers

        // Example of random filling (currently commented out)
        // Random rnd = new Random();
        // for (int i = 0; i < elements.length; i++) {
        //     elements[i] = rnd.nextInt();
        // }
        // Arrays.sort(elements);
        // for (int i = 0; i < elements.length; i++) {
        //     System.out.println(elements[i]);
        // }

        // deterministic filling using a formula
        for (int i = 0; i < elements.length; i++) {
            elements[i] = i * i + 5; // each element = i² + 5
        }

        // print array before sorting
        for (int i = 0; i < elements.length; i++) {
            System.out.println("[" + elements[i] + "]");
        }

        Arrays.sort(elements); // sort ascending (though already sorted)
        System.out.println();

        // print array after sorting
        for (int i = 0; i < elements.length; i++) {
            System.out.println("[" + elements[i] + "]");
        }
    }
}
