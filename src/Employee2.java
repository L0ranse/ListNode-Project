import java.util.Arrays; // to use array utility methods such as sort()

public class Employee2 {

    public static void main(String[] args) {
        int[] array = new int[3]; // create an integer array with 3 elements
        array[0] = 3;             // first element = 3
        array[1] = array[0] * 2;  // second element = 3 * 2 = 6
        array[2] = array[1] - array[0] * 3 - 2; // 6 - (3*3) - 2 = -5

        for (int i = 0; i < array.length; i++) { // print each element
            System.out.println(array[i]);
        }

        System.out.println(); // blank line for readability

        int[] mixedData = {7, 3, 5, 6, 98, 65, 4}; // unsorted array
        Arrays.sort(mixedData);                    // sort ascending
        for (int i = 0; i < mixedData.length; i++) {
            System.out.println(mixedData[i]);      // print sorted elements
        }
    }
}
