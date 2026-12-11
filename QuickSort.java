import java.util.Arrays;

public class QuickSort implements SortAlgorithm<Integer> {

    @Override
    public String getName() {
        return "Quick Sort";
    }

    @Override
    public void sort(Integer[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        quickSort(arr, 0, arr.length - 1);
    }

    private void quickSort(Integer[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private int partition(Integer[] arr, int low, int high) {
        Integer pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) <= 0) {
                i++;

                Integer temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Integer temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Simple test. The team benchmark program can call sort() directly.
    public static void main(String[] args) {
        Integer[] numbers = {8, 3, 1, 7, 0, 10, 2};

        QuickSort quickSort = new QuickSort();

        System.out.println("Algorithm: " + quickSort.getName());
        System.out.println("Before sorting: " + Arrays.toString(numbers));

        quickSort.sort(numbers);

        System.out.println("After sorting:  " + Arrays.toString(numbers));
    }
}
