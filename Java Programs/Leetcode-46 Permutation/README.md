# 🔀 Permutations (Backtracking — LeetCode 46)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-46-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Backtracking-007ACC?style=for-the-badge)

A clean Java implementation solving **LeetCode Problem #46: Permutations** using **Recursion & Backtracking**.

---

## 📌 Problem Overview

Given an array `nums` of **distinct** integers, generate and return all possible permutations in any order.

---

## 💡 Algorithm & Backtracking Logic

1. **Base Case**:
    * When the current permutation list reaches the length of the input array (`nums.size() == arr.length`), print/record the complete permutation and return.
2. **Choose, Explore & Unchoose (Backtracking)**:
    * Iterate through each element `arr[i]` in the input array.
    * **Choose**: If `arr[i]` is not already present in the current list (`!nums.contains(arr[i])`), append it to `nums`.
    * **Explore**: Recursively call `permutation(arr, nums)` to fill the remaining positions.
    * **Unchoose (Backtrack)**: Remove the last added element (`nums.remove(nums.size() - 1)`) so the next branch can explore alternative arrangements cleanly.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N \times N!)$ | There are $N!$ total permutations, and building/checking each permutation takes $\mathcal{O}(N)$ work. |
| **Space Complexity** | $\mathcal{O}(N)$ | Auxiliary recursion call stack and temporary list grow up to depth $N$ (excluding output storage). |

---

## 💻 Sample Execution

**Input Array:**
```text
arr = [1, 2, 3]