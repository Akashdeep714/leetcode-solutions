# 🧩 704. Binary Search

> **Difficulty:** 🟢 Easy  
> **Topics:** Array · Binary Search  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/binary-search/)

---

## 📝 Problem

Given a sorted array of unique integers `nums` and a `target` value, return the index of `target` if it exists in `nums`, or `-1` if it does not.

---

## 💡 Intuition

Because `nums` is sorted in ascending order, we do not need to scan elements one by one. By checking the middle element `nums[mid]`, we can determine whether `target` lies at `mid`, in the left sub-array, or in the right sub-array. If `target > nums[mid]`, then `target` cannot be at `mid` or anywhere to its left, allowing us to safely discard the entire left half by setting `left = mid + 1`. Conversely, if `target < nums[mid]`, we eliminate the right half by setting `right = mid - 1`. Halving the search region in each step allows us to locate the target or confirm its absence in logarithmic time.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Initialize two pointers, `left = 0` and `right = nums.length - 1`, defining the bounds of the active search range.
2. Enter a `while` loop that continues as long as `left <= right`.
3. Calculate the middle index of the current range: `mid = (left + right) / 2`.
4. Check if `nums[mid]` equals `target`; if so, immediately return `mid`.
5. If `target > nums[mid]`, eliminate `mid` and all elements to its left by setting `left = mid + 1`.
6. If `target < nums[mid]`, eliminate `mid` and all elements to its right by setting `right = mid - 1`.
7. If the loop exits because `left > right`, `target` is not present in the array, so return `-1`.

---

## ✅ Why This Works

The algorithm maintains the invariant that if `target` exists in `nums`, its index must lie within the inclusive range `[left, right]`. At each step, comparing `target` to `nums[mid]` either identifies the index directly or leverages the sorted property of `nums` to eliminate half of the remaining range without skipping potential matches. Because the range size decreases by at least half every iteration, the algorithm either locates `target` or shrinks the range to zero (`left > right`), correctly concluding that `target` is absent.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) — Each iteration of the loop reduces the search interval size `[left, right]` by roughly half, running in at most O(log n) steps for an array of size n.** |
| Space | **O(1) — The implementation only uses a fixed number of pointer variables (`left`, `right`, `mid`) without allocating additional data structures.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `0 ms` |
| Memory | `47.9 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Searching in a pre-sorted array can be done in O(log n) time by using binary search to repeatedly eliminate half of the remaining search range based on a middle element comparison.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/binary-search/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
