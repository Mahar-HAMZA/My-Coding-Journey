---

### 3. Max Heap Insertion (`README.md`)

```markdown filename="MaxHeapInsertion/README.md"
# ⬆️ Max Heap Insertion (Sift-Up / Heapify Up)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Max_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Heapify_Up-2EA44F?style=for-the-badge)

A clean Java implementation to insert a new element into a **Max Heap** and restore the heap order property using the **Heapify Up (Sift-Up)** technique.

---

## 📌 Problem Overview

Insert a new value into an existing **Max Heap** while preserving both:
1. The **Complete Binary Tree** shape property.
2. The **Max Heap Property** ($\text{Parent} \ge \text{Child}$).

---

## 💡 Algorithm & Approach (Bubble Up)

1. **Append at the End**: Place the new element at the next available index (`size - 1`) to keep the tree complete.
2. **Compare with Parent**: Compute the parent index using `parent = (i - 1) / 2`.
3. **Swap Upward**: While `i > 0` and `heap[i] > heap[parent]`:
    * Swap `heap[i]` and `heap[parent]`.
    * Update `i = parent` and continue until the root is reached or the parent is greater than or equal to the new node.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(\log N)$ | The newly inserted node moves up at most the height of the heap ($\log_2 N$). |
| **Space Complexity** | $\mathcal{O}(1)$ | Operates in-place using only index pointers (excluding the storage required for the new element). |

---

## 💻 Sample Execution

**Initial Max Heap:**
```text
[50, 30, 20, 15, 10]
Insert: 40