# 🌳 Binary Tree Postorder Traversal (LeetCode 145)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-145-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Binary_Tree-007ACC?style=for-the-badge)

A clean Java implementation to construct a **Binary Tree** from a preorder sequence and perform a recursive **Postorder Traversal** (**LeetCode Problem #145**).

---

## 📌 Problem Overview

Given the `root` of a binary tree, return the **postorder traversal** of its nodes' values following the **Left → Right → Root** sequence.

---

## 💡 Algorithm & Approach

1. **Tree Construction (`buildTree`)**:
    * Recursively reads elements from a preorder integer array where `-1` denotes a `null` child pointer.
    * Instantiates the current `Node`, then recursively builds its `left` and `right` subtrees.
2. **Postorder Traversal (`postorderTraversal`)**:
    * Initializes an `ArrayList<Integer>` to store visited node values.
    * Uses a recursive helper method (`addList`) to traverse the **left subtree**, traverse the **right subtree**, and then record the **current root's value**.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | Visits each of the $N$ nodes in the binary tree exactly once. |
| **Space Complexity** | $\mathcal{O}(H)$ | Recursion call stack requires space proportional to the height $H$ of the tree ($\mathcal{O}(\log N)$ for balanced trees, $\mathcal{O}(N)$ in the worst-case skewed tree). |

---

## 💻 Sample Execution

**Input Preorder Array:**
```text
[1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1]