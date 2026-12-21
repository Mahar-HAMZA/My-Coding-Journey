---

### 6. Min Heap Removal (`README.md`)

```markdown filename="MinHeapRemoval/README.md"
# 🗑️ Min Heap Removal (Extract Min)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Min_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Extract_Min-2EA44F?style=for-the-badge)

A clean Java implementation to **delete/extract the minimum element (root)** from a **Min Heap** and restore the heap order property using **Heapify Down**.

---

## 📌 Problem Overview

In a Min Heap, the smallest element is always at the root (index `0`). Extracting it requires replacing the root safely and pushing the replacement element down until every parent is smaller than or equal to its children.

---

## 💡 Algorithm & Approach (Swap & Sift-Down)

1. **Empty Check**: Verify the heap is not empty before extraction.
2. **Replace Root**: Save `min = heap[0]`, move the **last element** to the root (`heap[0] = heap[size - 1]`), and reduce `size` by `1`.
3. **Heapify Down**: Compare the new root with its left (`2*i + 1`) and right (`2*i + 2`) children, swapping it with the **smaller child** repeatedly until the Min Heap property holds.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(\log N)$ | Root swap is $\mathcal{O}(1)$ and downward heapification takes at most $\mathcal{O}(\log N)$ steps. |
| **Space Complexity** | $\mathcal{O}(1)$ | Rearranges elements in-place using constant extra space. |

---

## 💻 Sample Execution

**Initial Min Heap:**
```text
[5, 15, 10, 30, 50, 20]