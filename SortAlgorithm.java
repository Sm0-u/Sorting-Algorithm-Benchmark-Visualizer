public interface SortAlgorithm<T extends Comparable<T>> {
    String getName();
    void sort(T[] arr);
}

