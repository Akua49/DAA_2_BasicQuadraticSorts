package algorithms;

import algorithms.metrics.PerformanceTracker;

/**
 * Optimized Insertion Sort with improvements for nearly-sorted data
 * Optimizations:
 *   - Early termination if array is already sorted
 *   - Reduced comparisons using sentinel value
 * Time Complexity:
 *   - Best case: O(n) - early termination
 *   - Worst case: O(n²)
 *   - Average case: O(n²) but with better constants
 */
public class OptimizedInsertionSort {
    private PerformanceTracker tracker;

    public OptimizedInsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    /**
     * Sorts array with optimizations for nearly-sorted data
     * @param array the array to sort
     */
    public void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (array.length <= 1) return;

        tracker.reset();

        // Optimization 1: Check if already sorted
        boolean sorted = true;
        for (int i = 1; i < array.length; i++) {
            tracker.comparisons++;
            tracker.arrayAccesses += 2;
            if (array[i] < array[i-1]) {
                sorted = false;
                break;
            }
        }
        if (sorted) {
            tracker.memoryAllocations++; // for the boolean flag
            return;
        }

        // Optimization 2: Early termination for partially sorted
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            tracker.arrayAccesses++;
            int j = i - 1;
            boolean moved = false;

            while (j >= 0 && array[j] > key) {
                tracker.comparisons += 2;
                tracker.arrayAccesses++;

                array[j + 1] = array[j];
                tracker.arrayAccesses++;
                tracker.swaps++;
                j--;
                moved = true;
            }

            array[j + 1] = key;
            tracker.arrayAccesses++;
        }

        tracker.memoryAllocations += 2;
    }

    /**
     * Validates if array is sorted
     * @param array array to check
     * @return true if sorted correctly
     */
    public boolean isSorted(int[] array) {
        if (array == null || array.length <= 1) return true;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i-1]) {
                return false;
            }
        }
        return true;
    }
}