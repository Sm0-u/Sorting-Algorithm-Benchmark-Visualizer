import java.util.Random;

public class QuickSortBenchmark {

    private static final int[] SIZES = {100, 250, 500, 750, 1000};
    private static final int TRIALS = 5;

    public static void main(String[] args) {

        QuickSort quickSort = new QuickSort();

        System.out.println("Quick Sort Benchmark");
        System.out.println("Time unit: milliseconds");
        System.out.println("Each test is repeated 5 times.");
        System.out.println();

        String[] patterns = {
            "Sorted Data",
            "Random Data",
            "Reverse Sorted Data"
        };

        for (String pattern : patterns) {
            System.out.println("========================================");
            System.out.println(pattern);
            System.out.println("========================================");

            for (int size : SIZES) {
                runTest(quickSort, pattern, size);
            }

            System.out.println();
        }
    }

    private static void runTest(QuickSort quickSort, String pattern, int size) {

        double totalTime = 0;

        System.out.print("Input Size: " + size + " | ");

        for (int trial = 1; trial <= TRIALS; trial++) {

            Integer[] arr = createArray(pattern, size);

            long startTime = System.nanoTime();

            quickSort.sort(arr);

            long endTime = System.nanoTime();

            double timeMs = (endTime - startTime) / 1_000_000.0;
            totalTime += timeMs;

            if (!isSorted(arr)) {
                System.out.println("Sorting error!");
                return;
            }

            System.out.printf("Trial %d: %.4f ms  ", trial, timeMs);
        }

        double averageTime = totalTime / TRIALS;

        System.out.printf("Mean: %.4f ms%n", averageTime);
    }

    private static Integer[] createArray(String pattern, int size) {

        Integer[] arr = new Integer[size];
        Random random = new Random(100 + size);

        for (int i = 0; i < size; i++) {

            if (pattern.equals("Sorted Data")) {
                arr[i] = i + 1;

            } else if (pattern.equals("Reverse Sorted Data")) {
                arr[i] = size - i;

            } else {
                arr[i] = random.nextInt(size * 10);
            }
        }

        return arr;
    }

    private static boolean isSorted(Integer[] arr) {

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }

        return true;
    }
}
