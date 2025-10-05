package algorithms;

import algorithms.metrics.PerformanceTracker;

/**
 * Insertion Sort implementation with standard algorithm
 * Time Complexity:
 *   - Best case: O(n) when array is sorted
 *   - Worst case: O(n²) when array is reverse sorted
 *   - Average case: O(n²)
 * Space Complexity: O(1) - in-place sorting
 */
public class InsertionSort {
    private PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    /**
     * Sorts the array using insertion sort algorithm
     * @param array the array to be sorted
     */
    public void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (array.length <= 1) return;

        tracker.reset();

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            tracker.arrayAccesses++;
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                tracker.comparisons += 2;
                tracker.arrayAccesses++;

                array[j + 1] = array[j];
                tracker.arrayAccesses++;
                tracker.swaps++;
                j--;
            }

            array[j + 1] = key;
            tracker.arrayAccesses++;
        }
    }

    /**
     * Checks if array is sorted in ascending order
     * @param array the array to check
     * @return true if sorted, false otherwise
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