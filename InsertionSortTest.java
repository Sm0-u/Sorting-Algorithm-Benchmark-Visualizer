//Hawraa Menshed
//2231150145
import java.util.Arrays;
public class InsertionSortTest {
    public static void main(String[] args) {
        InsertionSort sorter = new InsertionSort();
        test(sorter,
                new Integer[]{5, 3, 4, 1, 2},
                new Integer[]{1, 2, 3, 4, 5},
                "Normal Test");
        test(sorter,
                new Integer[]{1, 2, 3, 4, 5},
                new Integer[]{1, 2, 3, 4, 5},
                "Already Sorted Test");
        test(sorter,
                new Integer[]{5, 4, 3, 2, 1},
                new Integer[]{1, 2, 3, 4, 5},
                "Reverse Order Test");
        test(sorter,
                new Integer[]{3, 1, 3, 2, 1},
                new Integer[]{1, 1, 2, 3, 3},
                "Duplicate Values Test");
        test(sorter,
                new Integer[]{-3, 5, -1, 2, 0},
                new Integer[]{-3, -1, 0, 2, 5},
                "Negative Numbers Test");
        test(sorter,
                new Integer[]{},
                new Integer[]{},
                "Empty Array Test");
        test(sorter,
                new Integer[]{7},
                new Integer[]{7},
                "Single Element Test");
    }
    public static void test(
            InsertionSort sorter,
            Integer[] input,
            Integer[] expected,
            String testName) {
        sorter.sort(input);
        if (Arrays.equals(input, expected)) {
            System.out.println(testName + ": PASS");
        } else {
            System.out.println(testName + ": FAIL");
        }
    }
}