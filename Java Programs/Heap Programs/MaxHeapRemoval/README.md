---

### 4. Max Heap Removal (`README.md`)

```markdown filename="MaxHeapRemoval/README.md"
# 🗑️ Max Heap Removal (Extract Max)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Max_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Extract_Max-2EA44F?style=for-the-badge)

A clean Java implementation to **delete/extract the maximum element (root)** from a **Max Heap** and restore the heap order property using **Heapify Down**.

---

## 📌 Problem Overview

In a Max Heap, the largest element always resides at the root (index `0`). Removing it requires efficiently filling the root position and re-establishing the Max Heap property without breaking the complete binary tree structure.

---

## 💡 Algorithm & Approach (Swap & Sift-Down)

1. **Empty Check**: Handle the edge case if the heap is empty.
2. **Save Root & Replace**: Store `max = heap[0]` (the element to remove). Replace the root with the **last element** in the heap (`heap[0] = heap[size - 1]`) and decrement `size`.
3. **Heapify Down**: Call `heapifyDown(0)` to bubble the new root downward by swapping it with its larger child until the Max Heap property is restored.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(\log N)$ | Replacement is $\mathcal{O}(1)$ and sifting down from the root takes at most $\mathcal{O}(\log N)$ swaps. |
| **Space Complexity** | $\mathcal{O}(1)$ | Operates directly in-place on the underlying array/list. |

---

## 💻 Sample Execution

**Initial Max Heap:**
```text
[50, 30, 40, 15, 10, 20]