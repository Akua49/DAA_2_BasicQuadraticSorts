package algorithms;

import algorithms.metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

class SelectionSortTest {

    @Test
    void testEmptyArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        int[] array = {};
        sorter.sort(array);
        assertEquals(0, array.length);
        assertTrue(sorter.isSorted(array));
    }

    @Test
    void testSingleElement() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        int[] array = {5};
        sorter.sort(array);
        assertArrayEquals(new int[]{5}, array);
        assertTrue(sorter.isSorted(array));
    }

    @Test
    void testSortedArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        int[] array = {1, 2, 3, 4, 5};
        sorter.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertTrue(sorter.isSorted(array));
    }

    @Test
    void testReverseArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        int[] array = {5, 4, 3, 2, 1};
        sorter.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
        assertTrue(sorter.isSorted(array));
    }

    @Test
    void testArrayWithDuplicates() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5};
        sorter.sort(array);
        assertArrayEquals(new int[]{1, 1, 2, 3, 4, 5, 5, 6, 9}, array);
        assertTrue(sorter.isSorted(array));
    }

    @Test
    void testNullArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        assertThrows(IllegalArgumentException.class, () -> sorter.sort(null));
    }

    @Test
    void testPropertyBasedRandomArrays() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);
        Random random = new Random();

        for (int test = 0; test < 50; test++) {
            int size = random.nextInt(200) + 1;
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(1000);
            }

            sorter.sort(array);
            assertTrue(sorter.isSorted(array), "Array should be sorted after selection sort");
        }
    }
}