# 🧩 75. Sort Colors

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Two Pointers · Sorting · Quicksort · Bubble Sort  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/sort-colors/)

---

## 📝 Problem

Given an array `nums` of $n$ elements colored 0 (red), 1 (white), or 2 (blue), sort the array in-place so that all 0s come first, followed by all 1s, and then all 2s.

---

## 💡 Intuition

To sort the elements in-place without using library sort functions, we can repeatedly find the minimum element in the unsorted suffix of the array and swap it into its correct place at the front of that suffix. By advancing from left to right, the array becomes progressively sorted. While this standard brute-force Selection Sort works for any input, it treats the problem as a general comparison sort and does not exploit the constraint that there are only three distinct color values.

---

## 🧠 Algorithmic Pattern

> **Selection Sort**

---

## 🚀 Approach

1. Iterate through the array with an outer loop variable `i` from `0` to `nums.length - 1` to define the start of the unsorted suffix.
2. Initialize `minIndex = i`, assuming the current position holds the smallest value in the remaining unsorted portion.
3. Run an inner loop with variable `j` from `i + 1` to `nums.length - 1` to scan the remainder of the array.
4. Compare `nums[j]` with `nums[minIndex]`, updating `minIndex = j` whenever a strictly smaller value is found.
5. After completing the inner loop scan, swap `nums[i]` with `nums[minIndex]` using a temporary variable `temp`.
6. Repeat this process until all positions from `0` to `n - 1` are placed in sorted order.

---

## ✅ Why This Works

Selection Sort maintains a loop invariant: at the start of iteration `i`, the subarray `nums[0...i-1]` contains the `i` smallest elements of the array in sorted order. The inner loop correctly finds the smallest element among `nums[i...n-1]`, and swapping it to index `i` preserves the invariant for `nums[0...i]`. Repeating this for all indices guarantees that all 0s, 1s, and 2s end up in non-decreasing order.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n^2) — The algorithm uses two nested loops resulting in $n(n-1)/2$ total comparisons, leading to a quadratic $O(n^2)$ time complexity.** |
| Space | **O(1) — The array is mutated in-place using a constant number of local variables (`minIndex`, `temp`, `i`, `j`), requiring $O(1)$ auxiliary space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `3 ms` |
| Memory | `42.6 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Selection Sort achieves in-place sorting using $O(1)$ extra space by repeatedly finding the minimum element, but for small key spaces (like 3 distinct colors), one-pass algorithms like the Dutch National Flag algorithm offer a more optimal $O(n)$ time complexity.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/sort-colors/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
