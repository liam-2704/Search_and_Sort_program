package testbed;

import java.util.*;

public class SearchAlgorithms {

    public static boolean linearSearch(List<Integer> list, int target) {
        for (int value : list) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static boolean binarySearch(List<Integer> sortedList, int target) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = sortedList.get(mid);

            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}