//Sara Alharbi
import java.util.Arrays;
import java.util.Random;

public class HeapSortBenchmark {

    public static void main(String[] args) {

        HeapSort heap = new HeapSort();
        Random random = new Random(42);

        int[] sizes = {1000, 8000};
        String[] types = {"Random", "Sorted", "Reverse"};

        // Warm-up
        for (int i = 0; i < 100; i++) {
            Integer[] warmup = new Integer[1000];
            for (int j = 0; j < warmup.length; j++) {
                warmup[j] = random.nextInt(10000);
            }
            heap.sort(warmup);
        }

        for (String type : types) {

            System.out.println("\nData Type: " + type);

            System.out.println(
                    "Size\tTrial1\tTrial2\tTrial3\tTrial4\tTrial5\tMean"
            );

            for (int size : sizes) {

                Integer[] original = new Integer[size];

                for (int i = 0; i < size; i++) {
                    if (type.equals("Sorted")) {
                        original[i] = i;
                    } else if (type.equals("Reverse")) {
                        original[i] = size - i;
                    } else {
                        original[i] = random.nextInt(10000);
                    }
                }

                double total = 0;

                System.out.print(size + "\t");

                for (int trial = 0; trial < 5; trial++) {

                    Integer[] arr = original.clone();

                    long start = System.nanoTime();

                    heap.sort(arr);

                    long end = System.nanoTime();

                    double time = (end - start) / 1000000.0;

                    total += time;

                    System.out.printf("%.6f\t", time);
                }

                double mean = total / 5;

                System.out.printf("%.6f%n", mean);
            }
        }
    }
}

