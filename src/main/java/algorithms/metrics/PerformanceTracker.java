package algorithms.metrics;

/**
 * Tracks performance metrics for sorting algorithms
 * Tracks comparisons, swaps, array accesses and memory operations
 */
public class PerformanceTracker {
    public long comparisons;
    public long swaps;
    public long arrayAccesses;
    public long memoryAllocations;

    public PerformanceTracker() {
        reset();
    }

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
        memoryAllocations = 0;
    }

    public String toCSV() {
        return comparisons + "," + swaps + "," + arrayAccesses + "," + memoryAllocations;
    }

    public static String getCSVHeader() {
        return "comparisons,swaps,arrayaccesses,memoryallocations";
    }
}