# 🗜️ String Compression (In-Place — LeetCode 443)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-443-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Arrays_%26_Strings-007ACC?style=for-the-badge)

A clean, single-pass Java implementation solving **LeetCode Problem #443: String Compression** using **In-Place Two-Pointer Overwriting** with $\mathcal{O}(1)$ auxiliary space.

---

## 📌 Problem Overview

Given an array of characters `chars`, compress it **in-place** using the following rules:

* Begin with an empty string `s`. For each group of **consecutive repeating characters** in `chars`:
    * If the group's length is `1`, append only the character to `s`.
    * Otherwise, append the character followed by the group's length (split into individual digit characters if $\ge 10$).
* Store the compressed characters directly back into the input array `chars` and return the **new length** of the compressed array.

---

## 💡 Algorithm & Approach (In-Place Two-Pointer)

1. **Pointer Initialization**:
    * `index`: Tracks the write position in `chars` for the compressed output.
    * `count`: Tracks the frequency of the current consecutive character group (initialized to `1`).
2. **Sequential Scan (`i = 1` to `chars.length - 1`)**:
    * **Matching Character (`chars[i] == chars[i - 1]`)**: Increment `count`.
    * **Group Boundary (`chars[i] != chars[i - 1]`)**:
        * Write `chars[i - 1]` at `chars[index++]`.
        * If `count > 1`, convert `count` into individual digit characters (`'1'`, `'0'`, etc.) and write them sequentially into `chars`, then reset `count = 1`.
3. **Final Group Handling**:
    * After the loop ends, flush the trailing character group (`chars[i - 1]`) and its count digits (if `count > 1`) into `chars`, then return `index + 1`.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N)$ | Performs a single linear pass over the character array of length $N$. |
| **Space Complexity** | $\mathcal{O}(1)$ | Modifies the input array directly in-place using constant auxiliary memory. |

---

## 💻 Sample Execution

**Example 1:**
```text
Input  : chars = ['a', 'a', 'a', 'b', 'c', 'd']
Output : 4
Modified Array Prefix : ['a', '3', 'b', 'c', 'd']  (first 4 elements: ['a', '3', 'b', 'c'])