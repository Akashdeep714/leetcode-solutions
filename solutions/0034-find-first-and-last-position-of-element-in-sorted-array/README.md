# 🧩 34. Find First and Last Position of Element in Sorted Array

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Binary Search  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)

---

## 📝 Problem

Given a sorted integer array `nums` and a value `target`, find the starting and ending indices of `target`. If `target` is not present, return `[-1, -1]`.

---

## 💡 Intuition

In a sorted array with duplicate values, finding a target via standard binary search may land on any of its multiple occurrences. To find the exact boundaries in $O(\log n)$ time, we can run two modified binary searches. The first search finds the leftmost boundary: whenever we encounter `nums[mid] == target`, we save `mid` as a candidate and continue searching in the left half (`right = mid - 1`) to see if an earlier occurrence exists. The second search finds the rightmost boundary by saving `mid` and continuing search in the right half (`left = mid + 1`). If the first search indicates that `target` does not exist, we can immediately return `[-1, -1]` without running the second search.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Check if `nums` is null or empty; if so, immediately return `[-1, -1]`.
2. Define a helper function `findFirstPos(nums, target)` that initializes `left = 0`, `right = nums.length - 1`, and `firstIdx = -1`.
3. In `findFirstPos`, execute a binary search loop while `left <= right`. Calculate `mid`, and if `nums[mid] == target`, update `firstIdx = mid` and move `right = mid - 1` to search the left subarray. Otherwise, adjust `left` or `right` as in standard binary search.
4. Call `findFirstPos` to get the starting index `first`. If `first == -1`, return `[-1, -1]` early since the target is not in the array.
5. Define a helper function `findLastPos(nums, target)` that initializes `left = 0`, `right = nums.length - 1`, and `lastIdx = -1`.
6. In `findLastPos`, execute a binary search loop while `left <= right`. Calculate `mid`, and if `nums[mid] == target`, update `lastIdx = mid` and move `left = mid + 1` to search the right subarray. Otherwise, adjust `left` or `right` as in standard binary search.
7. Call `findLastPos` to get the ending index `last` and return `new int[] {first, last}`.

---

## ✅ Why This Works

By continuing the binary search after finding a match instead of terminating early, each helper function enforces an invariant on the search direction. In `findFirstPos`, setting `right = mid - 1` when `nums[mid] == target` guarantees that if a smaller matching index exists, it will be found in a subsequent iteration; if none exists, `firstIdx` retains the smallest valid index found so far. Symmetrically, `findLastPos` advances `left = mid + 1` upon finding a match, ensuring `lastIdx` stores the largest valid index. Because the array is sorted, all occurrences of `target` lie continuously between `firstIdx` and `lastIdx`.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) —  execution consists of at most two binary searches over an array of size $n$, each running in $O(\log n)$ time.** |
| Space | **O(1) — The algorithm operates iteratively using a fixed number of integer variables without allocating extra memory proportional to the input size.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `0 ms` |
| Memory | `47.5 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When searching for the first or last occurrence of an element in a sorted array, modify standard binary search to record potential index matches while continuously shrinking the search window toward the targeted boundary.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
