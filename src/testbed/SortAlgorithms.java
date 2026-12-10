
package testbed;

import java.util.*;

public class SortAlgorithms {
    private static final Random RANDOM = new Random();

    public static int[] generateRandomIntArray(int size, int minInclusive, int maxInclusive) {
        int[] array = new int[size];
        int bound = maxInclusive - minInclusive + 1;
        for (int i = 0; i < size; i++) {
            array[i] = minInclusive + RANDOM.nextInt(bound);
        }
        return array;
    }

    public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
    }

    public static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    public static SortItem[] generateRandomSortItems(int size, long minInclusive, long maxInclusive) {
        SortItem[] array = new SortItem[size];
        long bound = maxInclusive - minInclusive + 1;
        for (int i = 0; i < size; i++) {
            long val = minInclusive + (Math.abs(RANDOM.nextLong()) % bound);
            array[i] = new SortItem(val);
        }
        return array;
    }

    public static void bubbleSort(SortItem[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    SortItem temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void insertionSort(SortItem[] array) {
        for (int i = 1; i < array.length; i++) {
            SortItem key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].compareTo(key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    public static void mergeSort(SortItem[] array) {
        if (array.length < 2) {
            return;
        }
        int mid = array.length / 2;
        SortItem[] left = new SortItem[mid];
        SortItem[] right = new SortItem[array.length - mid];

        System.arraycopy(array, 0, left, 0, mid);
        System.arraycopy(array, mid, right, 0, array.length - mid);

        mergeSort(left);
        mergeSort(right);
        merge(array, left, right);
    }

    private static void merge(SortItem[] result, SortItem[] left, SortItem[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
    }

    public static void quickSort(SortItem[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(SortItem[] array, int low, int high) {
        SortItem pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j].compareTo(pivot) <= 0) {
                i++;
                SortItem temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        SortItem temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }
}