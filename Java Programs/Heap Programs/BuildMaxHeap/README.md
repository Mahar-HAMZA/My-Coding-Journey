# 🏗️ Build Max Heap (Heapify Algorithm)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Max_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Bottom--Up_Heapify-2EA44F?style=for-the-badge)

A clean Java implementation to convert an arbitrary unsorted integer array into a valid **Max Heap** in-place using the **Bottom-Up Heapify** approach.

---

## 📌 Problem Overview

Given an unsorted array of integers representing a complete binary tree, rearrange the elements in-place so that the **Max Heap Property** holds for every node:

$$\text{arr}[i] \ge \text{arr}[2i + 1] \quad \text{and} \quad \text{arr}[i] \ge \text{arr}[2i + 2]$$

---

## 💡 Algorithm & Approach (Floyd's Bottom-Up Construction)

1. **Skip Leaf Nodes**: In a 0-indexed array of length $N$, nodes from index $\lfloor N/2 \rfloor$ to $N - 1$ are leaf nodes and already satisfy the heap property.
2. **Start from Last Non-Leaf Node**: Begin iterating backward from `i = (N / 2) - 1` down to `0`.
3. **Sift Down (Heapify)**: At each index `i`, invoke `heapifyDown(arr, N, i)` to push the element down until the subtree rooted at `i` satisfies the Max Heap property.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | Tight mathematical bound via bottom-up heapification (most nodes reside near the bottom and move very few levels). |
| **Space Complexity** | $\mathcal{O}(\log N)$ | Recursive call stack depth (or $\mathcal{O}(1)$ if implemented iteratively). |

---

## 💻 Sample Execution

**Input Array:**
```text
[3, 9, 2, 1, 4, 5]