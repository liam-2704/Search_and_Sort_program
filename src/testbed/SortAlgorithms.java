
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

    public static quickSort ([int array])
}