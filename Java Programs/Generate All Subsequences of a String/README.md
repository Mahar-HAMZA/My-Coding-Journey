# 🔤 Generate All Subsequences of a String (Recursion)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Concept](https://img.shields.io/badge/Concept-Recursion_%26_Backtracking-007ACC?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Strings-2EA44F?style=for-the-badge)

A clean Java implementation to generate all possible **subsequences** (power set) of a given string using the **Include / Exclude Recursive Pattern**.

---

## 📌 Problem Overview

Given a string `str` of length $N$, print all possible **subsequences** of the string.

* A **subsequence** is formed by deleting zero or more characters from the original string **without changing the relative order** of the remaining characters.
* A string of length $N$ has exactly $2^N$ total subsequences (including the empty subsequence `""`).

---

## 💡 Algorithm & Approach (Include / Exclude Recursion)

At every character index `i`, there are exactly **two choices**:

1. **Exclude the Character**: Leave `ans` unchanged and recursively move to `i + 1`.
2. **Include the Character**: Append `str.charAt(i)` to `ans` and recursively move to `i + 1`.
3. **Base Case**: When `i == str.length()`, all characters have been processed—print the accumulated subsequence `ans` and return.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N \cdot 2^N)$ | Generates $2^N$ subsequences, and string concatenation/copying at each branch takes up to $\mathcal{O}(N)$ time. |
| **Space Complexity** | $\mathcal{O}(N)$ | Maximum depth of the JVM recursion call stack is proportional to the string length $N$. |

---

## 💻 Sample Execution

**Input String:**
```text
str = "abc"