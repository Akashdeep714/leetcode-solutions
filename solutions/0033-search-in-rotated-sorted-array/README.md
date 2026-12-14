# 🧩 33. Search in Rotated Sorted Array

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Binary Search  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/search-in-rotated-sorted-array/)

---

## 📝 Problem

Given a rotated sorted array of distinct integers and a target value, find and return the target's index in O(log n) time, or return -1 if it is not present.

---

## 💡 Intuition

Even though the array has been rotated, dividing it at any middle element will always leave at least one half perfectly sorted. By comparing `nums[mid]` with `nums[right]`, we can determine whether the right half (`mid` to `right`) is sorted or if the left half (`left` to `mid`) is sorted. Once we identify the sorted half, we can check if `target` falls within its range; if it does, we narrow our search space to that half, and if it does not, we search the opposite half.

---

## 🧠 Algorithmic Pattern

> **Modified Binary Search**

---

## 🚀 Approach

1. Initialize two pointers, `left` to `0` and `right` to `nums.length - 1`.
2. Execute a `while` loop as long as `left <= right`.
3. Calculate the middle index `mid = left + (right - left) / 2` to avoid integer overflow.
4. If `nums[mid]` equals `target`, return `mid` immediately.
5. If `nums[mid] <= nums[right]`, the right segment from `mid` to `right` is sorted. Check if `target` lies strictly between `nums[mid]` and `nums[right]` (inclusive of `nums[right]`). If so, move `left = mid + 1`; otherwise, move `right = mid - 1`.
6. If `nums[mid] > nums[right]`, the left segment from `left` to `mid` is sorted. Check if `target` lies between `nums[left]` and `nums[mid]` (inclusive of `nums[left]`). If so, move `right = mid - 1`; otherwise, move `left = mid + 1`.
7. If the loop terminates without finding `target`, return `-1`.

---

## ✅ Why This Works

At every step, splitting a rotated sorted array at `mid` guarantees that at least one of the two halves is standard strictly increasing sorted. Because a standard sorted subarray allows deterministic range checking (`val >= start && val <= end`), we can decisively determine whether the target lies within the sorted half or the unsorted half. This invariant ensures we eliminate half of the remaining search space during each iteration while preserving the target if it exists.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) — Each iteration divides the search interval `[left, right]` in half, running in logarithmic time relative to the length of the array.** |
| Space | **O(1) — The algorithm only uses a few primitive variables (`left`, `right`, `mid`) and operates directly on the input array without allocating extra memory.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `0 ms` |
| Memory | `43.5 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When performing binary search on a rotated sorted array, leverage the property that at least one half of any subarray split is strictly sorted, allowing you to use simple range checks to discard half the search space at each step.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/search-in-rotated-sorted-array/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
