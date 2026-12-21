---

### 2. Max Heap Down / Heapify Down (`README.md`)

```markdown filename="MaxHeapDown/README.md"
# ⬇️ Max Heapify Down (Sift-Down Operation)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structure](https://img.shields.io/badge/Data_Structure-Max_Heap-007ACC?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Heapify_Down-2EA44F?style=for-the-badge)

A clean Java implementation of the **Heapify Down (Sift-Down / Percolate Down)** operation to restore the **Max Heap Property** starting from a given node index.

---

## 📌 Problem Overview

When a parent node's value violates the Max Heap property (i.e., it is smaller than one or both of its children), push that element downward through the tree until the subtree satisfies:

$$\text{Parent} \ge \max(\text{Left Child}, \text{Right Child})$$

---

## 💡 Algorithm & Approach

1. **Identify Children**: For a node at index `i`:
    * Left child: `left = 2 * i + 1`
    * Right child: `right = 2 * i + 2`
2. **Find Largest**: Assume `largest = i`. Compare `arr[largest]` with `arr[left]` (if `left < size`) and `arr[right]` (if `right < size`), updating `largest` accordingly.
3. **Swap & Continue**: If `largest != i`, swap `arr[i]` and `arr[largest]`, then repeat the heapify-down process at index `largest` until the node is in its valid position or becomes a leaf.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(\log N)$ | At most traverses from the root down to a leaf along the tree height $H = \lfloor \log_2 N \rfloor$. |
| **Space Complexity** | $\mathcal{O}(1)$ / $\mathcal{O}(\log N)$ | $\mathcal{O}(1)$ for iterative sift-down; $\mathcal{O}(\log N)$ for recursive call stack. |

---

## 💻 Sample Execution

**Input Array (Violation at index `0`):**
```text
[1, 9, 5, 4, 3, 2]