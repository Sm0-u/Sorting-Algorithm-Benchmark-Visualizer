public class MergeSort implements SortAlgorithm<Integer> {

    @Override
    public String getName() {
        return "Merge Sort";
    }

    @Override
    public void sort(Integer[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        Integer[] temp = new Integer[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }

    private void mergeSort(Integer[] arr, Integer[] temp, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    private void merge(Integer[] arr, Integer[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (arr[i].compareTo(arr[j]) <= 0) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int index = left; index <= right; index++) {
            arr[index] = temp[index];
        }
    }
}
