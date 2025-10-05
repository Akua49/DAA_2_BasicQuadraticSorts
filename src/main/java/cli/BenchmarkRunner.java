package cli;

import algorithms.InsertionSort;
import algorithms.OptimizedInsertionSort;
import algorithms.SelectionSort;
import algorithms.metrics.PerformanceTracker;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class BenchmarkRunner {
    public static void main(String[] args) {
        System.out.println("Insertion Sort Performance Analysis");

        // Test sizes up to 100000
        int[] sizes = {100, 1000, 10000};
        String[] types = {"Random", "Sorted", "Reverse", "NearlySorted"};

        try (FileWriter csvWriter = new FileWriter("benchmark_results.csv")) {
            // Write CSV header
            csvWriter.write("algorithm,array_type,size,time_ms,comparisons,swaps,arrayaccesses,memoryallocations\n");

            for (int size : sizes) {
                System.out.println("\nTesting size: " + size);

                // Generate test data once per size
                int[][] testArrays = {
                        generateRandomArray(size),
                        generateSortedArray(size),
                        generateReverseArray(size),
                        generateNearlySortedArray(size)
                };

                // Test both algorithms
                for (int i = 0; i < types.length; i++) {
                    testAlgorithm("BasicInsertion", testArrays[i], types[i], size, csvWriter);
                    testAlgorithm("OptimizedInsertion", testArrays[i], types[i], size, csvWriter);

                    // Also compare with built-in sort
                    testBuiltInSort(testArrays[i], types[i], size, csvWriter);
                }
            }

            System.out.println("\nResults saved to benchmark_results.csv");

        } catch (IOException e) {
            System.err.println("Error writing CSV: " + e.getMessage());
        }
    }

    private static void testAlgorithm(String algorithm, int[] array, String type, int size, FileWriter csvWriter)
            throws IOException {
        PerformanceTracker tracker = new PerformanceTracker();
        int[] testArray = array.clone();

        long startTime = System.nanoTime();

        if (algorithm.equals("BasicInsertion")) {
            InsertionSort sorter = new InsertionSort(tracker);
            sorter.sort(testArray);
        } else if (algorithm.equals("SelectionSort")) {
            SelectionSort sorter = new SelectionSort(tracker);
            sorter.sort(testArray);
        } else {
            OptimizedInsertionSort sorter = new OptimizedInsertionSort(tracker);
            sorter.sort(testArray);
        }

        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        // Verify sorting is correct
        boolean sorted = checkSorted(testArray);

        System.out.println(algorithm + " - " + type + ": " + durationMs + "ms, " +
                tracker.comparisons + " comparisons, " + tracker.swaps + " swaps" +
                (sorted ? "" : " [SORTING ERROR]"));

        // Write to CSV
        csvWriter.write(algorithm + "," + type + "," + size + "," + durationMs + "," +
                tracker.comparisons + "," + tracker.swaps + "," +
                tracker.arrayAccesses + "," + tracker.memoryAllocations + "\n");
    }

    private static void testBuiltInSort(int[] array, String type, int size, FileWriter csvWriter)
            throws IOException {
        int[] testArray = array.clone();

        long startTime = System.nanoTime();
        Arrays.sort(testArray);
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Arrays.sort() - " + type + ": " + durationMs + "ms");

        // Write to CSV (with placeholder metrics for built-in sort)
        csvWriter.write("Arrays.sort," + type + "," + size + "," + durationMs + ",0,0,0,0\n");
    }

    private static boolean checkSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i-1]) {
                return false;
            }
        }
        return true;
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10000);
        }
        return array;
    }

    private static int[] generateSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }

    private static int[] generateReverseArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = size - i;
        }
        return array;
    }

    private static int[] generateNearlySortedArray(int size) {
        int[] array = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            array[i] = i;
        }

        // Swap 5% of elements to create nearly sorted array
        for (int i = 0; i < size / 20; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = array[idx1];
            array[idx1] = array[idx2];
            array[idx2] = temp;
        }
        return array;
    }
}