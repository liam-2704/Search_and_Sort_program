package testbed;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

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
                    System.out.println("Choice " + choice + " not implemented.");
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
}