# Searching and Sorting Testbed (Java — 5p)

A console-based Java application created for the **Programming Languages 3** course to demonstrate and benchmark fundamental searching and sorting algorithms across all five project tiers (1p–5p).

## Features

1. **Linear Searching (1p):** Searches an `ArrayList` containing integers `0` through `9` sequentially and reports whether the target value is found.
2. **Binary Searching (2p):** Searches a sorted list of integers `0` through `9` using binary search and reports whether the target value is found.
3. **$O(n^2)$ Sorting (3p):** Generates 10 random integers in the range `[-100, 100]`, prints them before and after sorting with **Insertion Sort**.
4. **$O(n \log n)$ Sorting (4p):** Generates 10 random integers in the range `[-100, 100]`, prints them before and after sorting with **Quicksort**.
5. **Sorting Performance Benchmark (5p):** Benchmarks **Bubble Sort**, **Insertion Sort**, **Merge Sort**, and **Quicksort** on identical random datasets of `SortItem` objects (`long` values in `[-100000, 100000]`) across sizes `1,000` to `10,000`, measuring element comparisons and elapsed time (`ms`).

## Project Structure

```text
src/
└── testbed/
    ├── Main.java              # Console menu loop, input handling, and benchmark runner
    ├── SearchAlgorithms.java  # Linear search and binary search implementations
    ├── SortAlgorithms.java    # Bubble, Insertion, Merge, and Quick sort implementations
    └── SortItem.java          # Comparable long wrapper with shared comparison counter
