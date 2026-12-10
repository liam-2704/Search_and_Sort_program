package testbed;

public class SortItem implements Comparable<SortItem> {
    private static long comparisonCount = 0;
    private final long value;

    public SortItem(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    public static void resetComparisons() {
        comparisonCount = 0;
    }

    public static long getComparisonCount() {
        return comparisonCount;
    }

    @Override
    public int compareTo(SortItem other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }
}