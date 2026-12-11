//Sara Alharbi
import java.util.Arrays;

public class HeapSortTest {

    public static void main(String[] args) {

        HeapSort heap = new HeapSort();

        Integer[][] testCases = {
                {4, 10, 3, 5, 1},
                {1, 2, 3, 4, 5},
                {5, 4, 3, 2, 1},
                {3, 1, 3, 2},
                {-3, 5, -1, 0},
                {},
                {5}
        };

        for (int i = 0; i < testCases.length; i++) {

            Integer[] arr = testCases[i];
            Integer[] expected = arr.clone();

            Arrays.sort(expected);

            System.out.println("Test " + (i + 1));
            System.out.println("Input: " + Arrays.toString(arr));

            heap.sort(arr);

            System.out.println("Expected: " + Arrays.toString(expected));
            System.out.println("Actual: " + Arrays.toString(arr));

            if (Arrays.equals(arr, expected)) {
                System.out.println("PASS");
            } else {
                System.out.println("FAIL");
            }

            System.out.println();
        }
    }
}

