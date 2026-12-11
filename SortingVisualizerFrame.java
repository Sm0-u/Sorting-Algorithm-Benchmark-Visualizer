import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SortingVisualizerFrame extends JFrame {

    private List<SortAlgorithm<Integer>> algorithms;
    private JComboBox<String> algorithmBox;
    private JComboBox<String> dataTypeBox;
    private JTextField sizeField;
    private JTextArea resultArea;
    private BarPanel barPanel;

    private Integer[] currentArray;

    public SortingVisualizerFrame(List<SortAlgorithm<Integer>> algorithms) {
        this.algorithms = algorithms;

        setTitle("Sorting Algorithm Benchmark Visualizer");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));


        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        algorithmBox = new JComboBox<>();
        for (SortAlgorithm<Integer> algo : algorithms) {
            algorithmBox.addItem(algo.getName());
        }

        dataTypeBox = new JComboBox<>(new String[]{"Random", "Sorted", "Reverse"});
        sizeField = new JTextField("40", 6); // حجم افتراضي مناسب للرسم

        JButton generateBtn = new JButton("1. Generate Array");
        JButton sortVisualBtn = new JButton("2. Sort & Visualize");
        JButton benchmarkBtn = new JButton("3. Run Benchmark (5 Trials)");

        topPanel.add(new JLabel("Algorithm:"));
        topPanel.add(algorithmBox);
        topPanel.add(new JLabel("Data Type:"));
        topPanel.add(dataTypeBox);
        topPanel.add(new JLabel("Size:"));
        topPanel.add(sizeField);
        topPanel.add(generateBtn);
        topPanel.add(sortVisualBtn);
        topPanel.add(benchmarkBtn);

        add(topPanel, BorderLayout.NORTH);


        barPanel = new BarPanel();
        add(barPanel, BorderLayout.CENTER);


        resultArea = new JTextArea(8, 60);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);


        generateData();


        generateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateData();
            }
        });

        sortVisualBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runVisualSort();
            }
        });

        benchmarkBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runFullBenchmark();
            }
        });
    }


    private void generateData() {
        int size = Integer.parseInt(sizeField.getText().trim());
        String type = (String) dataTypeBox.getSelectedItem();

        if ("Sorted".equals(type)) {
            currentArray = HeapSortBenchmark.generateSortedArray(size);
        } else if ("Reverse".equals(type)) {
            currentArray = HeapSortBenchmark.generateReverseArray(size);
        } else {
            currentArray = HeapSortBenchmark.generateRandomArray(size);
        }

        barPanel.setArray(currentArray, Color.BLUE);
        resultArea.setText("Generated " + type + " array of size " + size + ".\n");
    }


    private void runVisualSort() {
        if (currentArray == null) return;

        int index = algorithmBox.getSelectedIndex();
        SortAlgorithm<Integer> selectedAlgo = algorithms.get(index);

        long start = System.currentTimeMillis();
        selectedAlgo.sort(currentArray);
        long end = System.currentTimeMillis();

        barPanel.setArray(currentArray, new Color(46, 139, 87)); // لون أخضر بعد الترتيب
        resultArea.append("Sorted using " + selectedAlgo.getName() + " in " + (end - start) + " ms.\n");
    }


    private void runFullBenchmark() {
        int size = Integer.parseInt(sizeField.getText().trim());
        String type = (String) dataTypeBox.getSelectedItem();
        int trials = 5;

        Integer[] baseArray;
        if ("Sorted".equals(type)) {
            baseArray = HeapSortBenchmark.generateSortedArray(size);
        } else if ("Reverse".equals(type)) {
            baseArray = HeapSortBenchmark.generateReverseArray(size);
        } else {
            baseArray = HeapSortBenchmark.generateRandomArray(size);
        }

        resultArea.setText("=== Benchmark Results (Size: " + size + " | Type: " + type + " | Trials: 5) ===\n");
        for (SortAlgorithm<Integer> algo : algorithms) {
            double avg = HeapSortBenchmark.measureAverageMillis(algo, baseArray, trials);
            resultArea.append(String.format("%-20s : %.3f ms\n", algo.getName(), avg));
        }
    }


    private static class BarPanel extends JPanel {
        private Integer[] array;
        private Color barColor = Color.BLUE;

        public void setArray(Integer[] array, Color color) {
            this.array = array;
            this.barColor = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (array == null || array.length == 0) return;

            int width = getWidth();
            int height = getHeight();


            int maxVal = 1;
            for (int val : array) {
                if (val > maxVal) maxVal = val;
            }


            int displayCount = Math.min(array.length, 150);
            int barWidth = Math.max(2, width / displayCount);

            g.setColor(barColor);
            for (int i = 0; i < displayCount; i++) {
                int barHeight = (int) (((double) array[i] / maxVal) * (height - 30));
                int x = i * barWidth;
                int y = height - barHeight;
                g.fillRect(x, y, barWidth - 1, barHeight);
            }
        }
    }
}
