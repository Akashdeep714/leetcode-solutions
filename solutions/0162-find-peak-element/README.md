# 🧩 162. Find Peak Element

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Binary Search  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/find-peak-element/)

---

## 📝 Problem

Find the index of any local peak element in an array where adjacent elements are distinct and out-of-bound indices are treated as negative infinity.

---

## 💡 Intuition

Even though the input array is unsorted, we can use binary search by analyzing the slope between the middle element and its adjacent neighbor. If `nums[mid] > nums[mid + 1]`, the slope is decreasing, which guarantees that a peak exists at `mid` or somewhere to its left (since the left boundary is effectively `-∞`). Conversely, if `nums[mid] < nums[mid + 1]`, the slope is increasing, guaranteeing a peak exists to the right of `mid`. Following the rising slope always leads to a local maximum.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Initialize `left` pointer to `0` and `right` pointer to `nums.length - 1`.
2. Execute a `while` loop while `left < right`.
3. Calculate the middle index using `mid = left + (right - left) / 2` to prevent potential integer overflow.
4. Compare `nums[mid]` with `nums[mid + 1]`.
5. If `nums[mid] > nums[mid + 1]`, update `right = mid` to search the left half (including `mid`).
6. Otherwise, if `nums[mid] < nums[mid + 1]`, update `left = mid + 1` to search the right half.
7. When `left == right`, the search space has converged to a single index; return `left`.

---

## ✅ Why This Works

The algorithm maintains the invariant that the interval `[left, right]` always contains at least one peak element. Because out-of-bounds elements are treated as `-∞` and adjacent elements are distinct, moving toward the larger of two adjacent elements (`nums[mid]` vs `nums[mid + 1]`) is guaranteed to head towards a peak. When `left == right`, the search window collapses to a single element that is strictly greater than both its implicit or explicit neighbors.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) — Each iteration of the loop halves the search space between `left` and `right`, completing in logarithmic time relative to the length of the array.** |
| Space | **O(1) — The algorithm only uses three primitive pointer variables (`left`, `right`, and `mid`), requiring constant extra space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `0 ms` |
| Memory | `43.4 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Binary search is not restricted to globally sorted arrays; it can be applied whenever a localized decision (such as slope comparison) guarantees the existence of a target in one half of the search range.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/find-peak-element/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
