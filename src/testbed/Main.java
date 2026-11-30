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
                case "4":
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
        System.out.println("Q)     Quit");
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

        boolean found = linearSearch(data, target);
        System.out.println();
        System.out.println(found ? "Found" : "Not found");
    }

    private static boolean linearSearch(List<Integer> list, int target) {
        for (int value : list) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    private static void handleBinarySearch(Scanner scanner) {
        List<Integer> data = createBaseList();
        Collections.sort(data);

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        int target = readInt(scanner);

        boolean found = binarySearch(data, target);
        System.out.println();
        System.out.println(found ? "Found" : "Not found");
    }

    private static boolean binarySearch(List<Integer> sortedList, int target) {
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
}