# ✂️ Remove Nth Node From End of List (LeetCode 19)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-19-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Singly_Linked_List-007ACC?style=for-the-badge)

A clean, single-pass Java implementation solving **LeetCode Problem #19: Remove Nth Node From End of List** using the **Dummy Node & Two-Pointer Gap Technique**.

---

## 📌 Problem Overview

Given the `head` of a singly linked list, remove the $n^{\text{th}}$ node from the **end** of the list in a single pass and return its updated head.

---

## 💡 Algorithm & Approach (One-Pass Two-Pointer with Dummy Node)

1. **Dummy Node Initialization**: Create a sentinel `dummy` node pointing to `head` (`dummy.next = head`) to cleanly handle edge cases such as deleting the head node itself or single-node lists.
2. **Create Pointer Gap**: Initialize both `slow` and `fast` at `dummy`, then advance `fast` by $n + 1$ steps so there is an exact gap of $n$ nodes between them.
3. **Simultaneous Traversal**: Move both `slow` and `fast` forward one step at a time until `fast` reaches `null`. At this point, `slow` sits directly before the target node.
4. **Node Removal**: Bypass the $n^{\text{th}}$ node from the end using `slow.next = slow.next.next` and update `head = dummy.next`.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(L)$ | Traverses the linked list of length $L$ in a single pass. |
| **Space Complexity** | $\mathcal{O}(1)$ | Uses constant auxiliary space with only a single dummy node and two pointers. |

---

## 💻 Sample Execution

**Input Configuration:**
```text
List: 10 -> 20 -> 30 -> 40 -> 50 -> null
n = 2