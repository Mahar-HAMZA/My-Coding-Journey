# 🔁 Linked List Cycle Detection (Floyd's Algorithm — LeetCode 141)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-141-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Singly_Linked_List-007ACC?style=for-the-badge)

A clean Java implementation solving **LeetCode Problem #141: Linked List Cycle** using **Floyd's Cycle-Finding Algorithm (Slow & Fast Pointers)**.

---

## 📌 Problem Overview

Given the `head` of a singly linked list, determine whether the linked list contains a **cycle** (loop).

* A cycle exists if a node in the list can be reached again by continuously following the `next` pointer.
* Return `true` if there is a cycle in the linked list; otherwise, return `false`.

---

## 💡 Algorithm & Approach (Two-Pointer / Tortoise & Hare)

1. **Pointer Initialization**: Initialize two pointers, `slow` and `fast`, both starting at `head`.
2. **Traversal**: Move `slow` by **1 step** (`slow = slow.next`) and `fast` by **2 steps** (`fast = fast.next.next`) in each iteration while `fast != null && fast.next != null`.
3. **Cycle Detection**:
    * If a cycle exists, the `fast` pointer will eventually lap and meet the `slow` pointer (`slow == fast`), returning `true`.
    * If `fast` reaches `null`, the list terminates without a loop, returning `false`.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | In the worst case, the fast pointer traverses the list and catches the slow pointer within $\mathcal{O}(N)$ steps. |
| **Space Complexity** | $\mathcal{O}(1)$ | Uses constant auxiliary space with only two node references (`slow` and `fast`), avoiding extra hash sets. |

---

## 💻 Sample Execution

**Input Configuration:**
```text
arr = [3, 2, 0, -4], pos = 1