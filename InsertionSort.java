//Hawraa Menshed
//2231150145

public class InsertionSort implements SortAlgorithm<Integer> {
    public String getName() {
        return "Insertion Sort";
    }
    public void sort(Integer[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Integer key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
