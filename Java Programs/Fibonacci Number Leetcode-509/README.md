# 🔢 Fibonacci Number (Recursive Approach — LeetCode 509)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-509-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Concept](https://img.shields.io/badge/Concept-Recursion-007ACC?style=for-the-badge)

A clean Java implementation solving **LeetCode Problem #509: Fibonacci Number** using **Recursion**.

---

## 📌 Problem Overview

The **Fibonacci numbers**, commonly denoted $F(n)$, form a sequence where each number is the sum of the two preceding ones, starting from $0$ and $1$:

$$F(0) = 0, \quad F(1) = 1$$

$$F(n) = F(n - 1) + F(n - 2), \quad \text{for } n > 1$$

Given an integer `n`, calculate and return $F(n)$.

---

## 💡 Algorithm & Recursive Logic

1. **Base Cases**:
    * If `n <= 0`, return `0` (safely handles both `n = 0` and negative edge inputs without infinite recursion).
    * If `n == 1`, return `1`.
2. **Recursive Step**:
    * Compute and return `fiboNumber(n - 1) + fiboNumber(n - 2)`, breaking the problem down into two smaller subproblems until the base cases are reached.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(2^N)$ | Each recursive call branches into two sub-calls, forming a binary recursion tree of depth $N$. |
| **Space Complexity** | $\mathcal{O}(N)$ | Maximum depth of the JVM recursion call stack is proportional to $N$. |

---

## 💻 Sample Execution

**Input (`n = -4`):**
```text
0