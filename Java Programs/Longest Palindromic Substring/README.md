# 🪞 Longest Palindromic Substring (LeetCode 5)

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-5-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)
![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=for-the-badge)
![Data Structure](https://img.shields.io/badge/Data_Structure-Strings-007ACC?style=for-the-badge)

A clean Java implementation solving **LeetCode Problem #5: Longest Palindromic Substring** using the **Expand Around Center** technique.

---

## 📌 Problem Overview

Given a string `s`, find and return the **longest palindromic substring** in `s` (a contiguous sequence of characters that reads the same forward and backward).

---

## 💡 Algorithm & Approach (Expand Around Center)

1. **Center Selection**: Every palindrome mirrors around its center. A string of length $N$ has $2N - 1$ possible centers:
    * **Odd-length palindromes**: Centered at a single character (`left = i, right = i`).
    * **Even-length palindromes**: Centered between two adjacent characters (`left = i, right = i + 1`).
2. **Outward Expansion**: For each index `i`, expand `left` and `right` pointers outward while `left >= 0`, `right < s.length()`, and `s.charAt(left) == s.charAt(right)`.
3. **Track Maximum Window**: Keep track of the `start` and `end` indices of the longest palindrome found so far and extract `s.substring(start, end + 1)`.

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :---: | :--- |
| **Time Complexity** | $\mathcal{O}(N^2)$ | Iterates through $N$ centers, with each outward expansion taking up to $\mathcal{O}(N)$ steps in the worst case. |
| **Space Complexity** | $\mathcal{O}(1)$ | Uses constant auxiliary space with only index boundary pointers (excluding output substring). |

---

## 💻 Sample Execution

**Example 1:**
```text
Input  : s = "babad"
Output : "bab"  (Note: "aba" is also a valid longest palindrome)