# 🧩 153. Find Minimum in Rotated Sorted Array

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Binary Search  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)

---

## 📝 Problem

Find the minimum element in an array of unique integers sorted in ascending order and rotated between 1 and n times.

---

## 💡 Intuition

In a rotated sorted array with unique elements, comparing the middle element `nums[mid]` with the rightmost element `nums[right]` indicates where the rotation pivot (minimum element) lies. If `nums[mid] > nums[right]`, the pivot must exist strictly to the right of `mid`. Otherwise, the minimum lies at `mid` or to its left.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Initialize two pointers: `left = 0` and `right = nums.length - 1`.
2. Iterate while `left < right`, calculating `mid = left + (right - left) / 2`.
3. If `nums[mid] > nums[right]`, narrow the search range to the right half by setting `left = mid + 1`.
4. Otherwise, narrow the search range to the left half including `mid` by setting `right = mid`.
5. Once `left == right`, return `nums[left]`, which points to the minimum element.

---

## ✅ Why This Works

Because the array was originally sorted before rotation and contains unique values, comparing `nums[mid]` to `nums[right]` deterministically identifies which half contains the unsorted drop point. Halving the search space at each iteration guarantees convergence to the absolute minimum in logarithmic steps.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) — The binary search loop eliminates half of the remaining search space during each iteration, executing in O(log n) total time.** |
| Space | **O(1) — The algorithm operates in-place using only a constant number of primitive variables for index tracking.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `0 ms` |
| Memory | `43.1 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Comparing the middle element against the right boundary natively handles both rotated and non-rotated (fully sorted) arrays without requiring special case checks.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
