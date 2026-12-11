import java.util.Random;

public class MergeSortBenchmark {

    private static final int[] SIZES = {
            1000, 2000, 4000, 8000
    };

    private static final int TRIALS = 5;

    public static void main(String[] args) {
        Random random = new Random();

        System.out.println("Merge Sort Benchmark");
        System.out.println("Number of trials: " + TRIALS);

        for (int size : SIZES) {
            Integer[] randomData = new Integer[size];
            Integer[] sortedData = new Integer[size];
            Integer[] reverseData = new Integer[size];

            for (int i = 0; i < size; i++) {
                randomData[i] = random.nextInt(10000);
                sortedData[i] = i;
                reverseData[i] = size - i;
            }

            System.out.println("\nInput Size: " + size);
            runBenchmark("Random", randomData);
            runBenchmark("Sorted", sortedData);
            runBenchmark("Reverse", reverseData);
        }
    }

    private static void runBenchmark(String type, Integer[] original) {
        long totalTime = 0;

        System.out.println(type + " Data:");

        for (int trial = 1; trial <= TRIALS; trial++) {
            Integer[] arr = original.clone();
            MergeSort sorter = new MergeSort();

            long startTime = System.nanoTime();
            sorter.sort(arr);
            long endTime = System.nanoTime();

            long elapsedNs = endTime - startTime;
            totalTime += elapsedNs;

            System.out.printf("Trial %d: %.3f ms%n",
                    trial, elapsedNs / 1_000_000.0);
        }

        double averageNs = totalTime / (double) TRIALS;
        double averageMs = averageNs / 1_000_000.0;

        System.out.printf("Average Time: %.3f ms%n", averageMs);
    }
}
