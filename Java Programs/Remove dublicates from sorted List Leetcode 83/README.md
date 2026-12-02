# 🧹 Remove Duplicates from Sorted List (LeetCode 83)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-83-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Singly_Linked_List-007ACC?style=for-the-badge)

A clean, single-pass Java implementation solving **LeetCode Problem #83: Remove Duplicates from Sorted List** using an **In-Place Two-Pointer Approach**.

---

## 📌 Problem Overview

Given the `head` of a **sorted** singly linked list, delete all duplicate nodes such that each element appears only once, and return the linked list sorted as well.

---

## 💡 Algorithm & Approach (Two-Pointer In-Place Traversal)

1. **Pointer Initialization**:
    * Set `slow` at `head` to track the last confirmed unique node.
    * Set `fast` at `head.next` (after verifying `head != null`) to scan upcoming nodes.
2. **Comparison & Unlinking**:
    * While `fast != null`, compare `slow.data` with `fast.data`:
        * **Duplicate Found (`slow.data == fast.data`)**: Bypass the duplicate node via `slow.next = fast.next` and advance only `fast` (`fast = fast.next`) to check for consecutive duplicates.
        * **Distinct Value (`slow.data != fast.data`)**: Advance both `slow` and `fast` one step forward.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | Each node in the linked list of length $N$ is visited once. |
| **Space Complexity** | $\mathcal{O}(1)$ | Modifies links directly in-place using only two node pointers (`slow` and `fast`). |

---

## 💻 Sample Execution

**Input Linked List:**
```text
1 -> 1 -> 2 -> 3 -> 3 -> null