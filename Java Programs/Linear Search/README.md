# 🔍 Linear Search Algorithms in Java

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Algorithm](https://img.shields.io/badge/Algorithm-Linear_Search-007ACC?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-1D_%26_2D_Arrays-2EA44F?style=for-the-badge)

A collection of clean Java implementations demonstrating **Linear Search** and its common variations across **1D and 2D arrays**.

---

## 📌 Implemented Variations

| # | Program | Description | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :---: | :---: |
| **1** | **Linear Search (Basic)** | Searches sequentially through a 1D array and returns the first matching index (or `-1` if not found). | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ |
| **2** | **Count Occurrences** | Traverses the entire array to count how many times a target element appears. | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ |
| **3** | **Find Multiple Indices** | Collects and returns/prints all index positions where the target element occurs in the array. | $\mathcal{O}(N)$ | $\mathcal{O}(K)$ |
| **4** | **Search in 2D Array** | Performs row-by-row and column-by-column traversal on a 2D matrix to locate `[row, col]` coordinates of a target value. | $\mathcal{O}(R \times C)$ | $\mathcal{O}(1)$ |

*(Note: $N$ = array length, $K$ = number of target occurrences, $R$ = rows, $C$ = columns.)*

---

## 💡 How It Works

1. **Sequential Inspection**: Starts from index `0` and compares each element against the target value one by one.
2. **No Sorting Required**: Works directly on both **sorted and unsorted** datasets.
3. **2D Matrix Extension**: Uses nested loops (`rows` $\rightarrow$ `columns`) to locate elements in two-dimensional grids and returns exact `[row, column]` coordinates.

---

## 💻 Sample Runs

### 1. Basic & Multiple Indices (1D Array)
```text
Input Array : [10, 25, 30, 25, 40, 25]
Target      : 25

First Index : 1
Occurrences : 3
All Indices : [1, 3, 5]