package testbed;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleLinearSearch(scanner);
                    break;
                case "2":
                    handleBinarySearch(scanner);
                    break;
                case "3":
                    handleQuadraticSort();
                    break;
                case "4":
                    handleLogLinearSort();
                    break;
                case "5":
                    handleSortingPerformance();
                    break;
                case "q":
                case "Q":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }

            if (running) {
                System.out.println();
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)     Linear searching");
        System.out.println("2)     Binary searching");
        System.out.println("3)     n^2 type of sorting");
        System.out.println("4)     n * log(n) type of sorting");
        System.out.println("5)     Sorting performance");
        System.out.println();
        System.out.println("q/Q)   Quit");
        System.out.println();
        System.out.print("Your choice: ");
    }

    private static List<Integer> createBaseList() {
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i <= 9; i++) {
            values.add(i);
        }
        return values;
    }

    private static void handleLinearSearch(Scanner scanner) {
        List<Integer> data = createBaseList();
        System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
        int target = readInt(scanner);

        boolean found = SearchAlgorithms.linearSearch(data, target);
        System.out.println();
        System.out.println(found ? "Found" : "Not found");
    }

    private static void handleBinarySearch(Scanner scanner) {
        List<Integer> data = createBaseList();
        Collections.sort(data);

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        int target = readInt(scanner);

        boolean found = SearchAlgorithms.binarySearch(data, target);
        System.out.println();
        System.out.println(found ? "Found" : "Not found");
    }

    private static void handleQuadraticSort() {
        int[] numbers = SortAlgorithms.generateRandomIntArray(10, -100, 100);

        System.out.println();
        System.out.println("Data set before insertion sorting:");
        SortAlgorithms.printArray(numbers);

        SortAlgorithms.insertionSort(numbers);

        System.out.println();
        System.out.println("Data set after insertion sorting:");
        SortAlgorithms.printArray(numbers);
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static void handleLogLinearSort() {
        int[] numbers = SortAlgorithms.generateRandomIntArray(10, -100, 100);

        System.out.println();
        System.out.println("Data set before quicksort:");
        SortAlgorithms.printArray(numbers);

        SortAlgorithms.quickSort(numbers, 0, numbers.length - 1);

        System.out.println();
        System.out.println("Data set after quicksort:");
        SortAlgorithms.printArray(numbers);
    }

    private static void handleSortingPerformance() {
        int baseN = 1000;
        int steps = 10;
        int[] sizes = new int[steps];
        for (int i = 0; i < steps; i++) {
            sizes[i] = baseN * (i + 1);
        }

        String[] names = { "bubbleSort", "insertionSort", "mergeSort", "quickSort" };
        long[][] comparisons = new long[names.length][steps];
        long[][] timesMs = new long[names.length][steps];

        for (int s = 0; s < steps; s++) {
            SortItem[] baseData = SortAlgorithms.generateRandomSortItems(sizes[s], -100000L, 100000L);

            for (int a = 0; a < names.length; a++) {
                SortItem[] copy = Arrays.copyOf(baseData, baseData.length);
                SortItem.resetComparisons();
                long startNs = System.nanoTime();

                switch (a) {
                    case 0:
                        SortAlgorithms.bubbleSort(copy);
                        break;
                    case 1:
                        SortAlgorithms.insertionSort(copy);
                        break;
                    case 2:
                        SortAlgorithms.mergeSort(copy);
                        break;
                    case 3:
                        SortAlgorithms.quickSort(copy, 0, copy.length - 1);
                        break;
                }

                long elapsedMs = (System.nanoTime() - startNs) / 1_000_000L;
                comparisons[a][s] = SortItem.getComparisonCount();
                timesMs[a][s] = elapsedMs;
            }
        }

        System.out.printf("%-34s", "");
        for (int size : sizes) {
            System.out.printf("%-12d", size);
        }
        System.out.println();

        for (int a = 0; a < names.length; a++) {
            System.out.printf("%-34s", names[a] + ",random,comparisons");
            for (int s = 0; s < steps; s++) {
                System.out.printf("%-12d", comparisons[a][s]);
            }
            System.out.println();

            System.out.printf("%-34s", names[a] + ",random,ms");
            for (int s = 0; s < steps; s++) {
                System.out.printf("%-12d", timesMs[a][s]);
            }
            System.out.println();
        }
    }
}