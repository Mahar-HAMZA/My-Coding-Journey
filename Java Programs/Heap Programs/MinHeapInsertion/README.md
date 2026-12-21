---

### 5. Min Heap Insertion (`README.md`)

```markdown filename="MinHeapInsertion/README.md"
# ⬆️ Min Heap Insertion (Sift-Up / Heapify Up)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Min_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Heapify_Up-2EA44F?style=for-the-badge)

A clean Java implementation to insert a new element into a **Min Heap** and maintain the heap order property using **Heapify Up (Sift-Up)**.

---

## 📌 Problem Overview

Insert a new value into an existing **Min Heap** while maintaining:
1. The **Complete Binary Tree** shape property.
2. The **Min Heap Property** ($\text{Parent} \le \text{Child}$).

---

## 💡 Algorithm & Approach (Bubble Up)

1. **Append at the End**: Insert the new value at the last index (`size - 1`) to preserve completeness.
2. **Locate Parent**: Calculate the parent index via `parent = (i - 1) / 2`.
3. **Swap Upward**: While `i > 0` and `heap[i] < heap[parent]`:
    * Swap `heap[i]` with `heap[parent]`.
    * Set `i = parent` and repeat until the element settles at its correct position.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(\log N)$ | At most traverses upward along the height of the heap ($\log_2 N$). |
| **Space Complexity** | $\mathcal{O}(1)$ | Performs swaps in-place without extra auxiliary memory. |

---

## 💻 Sample Execution

**Initial Min Heap:**
```text
[10, 15, 20, 30, 50]
Insert: 5