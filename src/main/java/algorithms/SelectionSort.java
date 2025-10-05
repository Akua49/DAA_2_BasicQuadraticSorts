package algorithms;

import algorithms.metrics.PerformanceTracker;

/**
 * Selection Sort implementation with early termination optimization
 * Time Complexity:
 *   - Best case: O(n²)
 *   - Worst case: O(n²)
 *   - Average case: O(n²)
 * Space Complexity: O(1) - in-place sorting
 */
public class SelectionSort {
    private PerformanceTracker tracker;

    public SelectionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    /**
     * Sorts array using selection sort with early termination
     * @param array the array to sort
     */
    public void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (array.length <= 1) return;

        tracker.reset();

        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;

            // Find minimum element in unsorted part
            for (int j = i + 1; j < array.length; j++) {
                tracker.comparisons++;
                tracker.arrayAccesses += 2;
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Early termination optimization
            if (minIndex == i) {
                // Element is already in correct position
                continue;
            }

            // Swap the found minimum element with first element
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;

            tracker.arrayAccesses += 4; // 2 reads + 2 writes
            tracker.swaps++;
        }
    }

    /**
     * Checks if array is sorted
     * @param array array to check
     * @return true if sorted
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