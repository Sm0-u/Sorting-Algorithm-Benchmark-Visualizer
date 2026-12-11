import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<SortAlgorithm<Integer>> algorithms = new ArrayList<>();




        algorithms.add(new InsertionSort());
        algorithms.add(new MergeSort());
        algorithms.add(new QuickSort());
        algorithms.add(new HeapSort());

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                SortingVisualizerFrame frame = new SortingVisualizerFrame(algorithms);
                frame.setVisible(true);
            }
        });
    }
}
