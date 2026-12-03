# 🗑️ Remove Linked List Elements (LeetCode 203)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-203-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Singly_Linked_List-007ACC?style=for-the-badge)

A clean, single-pass Java implementation solving **LeetCode Problem #203: Remove Linked List Elements** using an **In-Place Two-Pointer Traversal**.

---

## 📌 Problem Overview

Given the `head` of a singly linked list and an integer `val`, remove all nodes of the linked list that have `Node.data == val`, and return the updated list.

---

## 💡 Algorithm & Approach (Two-Pointer In-Place Deletion)

1. **Pointer Initialization**:
    * Initialize `slow = null` to keep track of the previous retained node.
    * Initialize `fast = head` to inspect each node sequentially.
2. **Traversal & Conditional Unlinking**:
    * **Head Match (`fast == head && fast.data == val`)**: Advance `head` to `fast.next`, update `slow`, and move `fast` forward. This handles single or consecutive target values right at the start of the list.
    * **Internal/Tail Match (`fast.data == val`)**: Bypass the target node by linking `slow.next = fast.next` and advance `fast`.
    * **Non-Matching Node**: Advance both `slow = fast` and `fast = fast.next`.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | Inspects every node in the linked list of length $N$ exactly once. |
| **Space Complexity** | $\mathcal{O}(1)$ | Operates directly in-place using only two node pointers (`slow` and `fast`). |

---

## 💻 Sample Execution

**Input Configuration:**
```text
List: 1 -> 2 -> 2 -> 2 -> 3 -> null
val = 2