# 🧩 1200. Minimum Absolute Difference

> **Difficulty:** 🟢 Easy  
> **Topics:** Array · Sorting  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/minimum-absolute-difference/)

---

## 📝 Problem

Find all pairs of elements with the minimum absolute difference in an array of distinct integers, returning them in ascending order.

---

## 💡 Intuition

The absolute difference between any two numbers is minimized when the numbers are as close to each other as possible on the number line. Sorting the array places adjacent elements closest to each other, meaning the minimum absolute difference in the entire array must exist between a pair of consecutive elements in the sorted array.

---

## 🧠 Algorithmic Pattern

> **Sorting & Adjacent Scanning**

---

## 🚀 Approach

1. Sort the array in ascending order using Java's built-in sorting method.
2. Iterate through adjacent consecutive elements (arr[i] and arr[i-1]) to compute the overall minimum absolute difference.
3. Iterate through adjacent elements again (or maintain dynamically) to collect all adjacent pairs whose difference matches the minimum difference.
4. Return the resulting list of paired elements.

---

## ✅ Why This Works

In a sorted array, for any indices i < j < k, the difference arr[k] - arr[i] is strictly greater than or equal to arr[j] - arr[i] and arr[k] - arr[j]. Therefore, non-adjacent elements can never have a smaller absolute difference than the adjacent elements between them. Checking only adjacent pairs in sorted order guarantees finding all minimal difference pairs.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(N log N) — Sorting the array of size N takes O(N log N) time. The subsequent scan(s) over adjacent elements take O(N) time. The overall time complexity is dominated by sorting, yielding O(N log N).** |
| Space | **O(N) — Java's primitive array sort (Dual-Pivot Quicksort) requires O(log N) auxiliary space for the call stack. The output list requires up to O(N) space to store the pair results.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `21 ms` |
| Memory | `63.3 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Sorting reduces an O(N^2) search across all pair combinations into an O(N) linear scan over adjacent elements, taking advantage of ordering properties.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/minimum-absolute-difference/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
