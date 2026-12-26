# 🧩 164. Maximum Gap

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Sorting · Bucket Sort · Radix Sort · Pigeonhole Principle  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/maximum-gap/)

---

## 📝 Problem

Find the maximum difference between any two consecutive elements in an array if it were sorted, returning 0 if the array contains fewer than two elements.

---

## 💡 Intuition

To find the maximum gap between elements in sorted order, the most straightforward baseline approach is to explicitly sort the array first. Once sorted, any two elements that are adjacent in value will also be physically adjacent in the array. A single linear scan comparing consecutive elements `nums[i] - nums[i - 1]` is then sufficient to track the global maximum gap. Note that while this solution works correctly, it relies on comparison-based sorting rather than a linear-time technique like Bucket Sort or Radix Sort.

---

## 🧠 Algorithmic Pattern

> **Sorting**

---

## 🚀 Approach

1. Check if the input array `nums` is `null` or contains fewer than 2 elements, returning `0` immediately if true.
2. Sort the input array `nums` in non-decreasing order using `Arrays.sort(nums)`.
3. Initialize `maxG` to the difference between the second and first elements (`nums[1] - nums[0]`).
4. Iterate through the array with a loop variable `i` starting from index `2` up to `nums.length - 1`.
5. Calculate the difference between the current element and its predecessor (`nums[i] - nums[i - 1]`).
6. Update `maxG` using `Math.max(maxG, nums[i] - nums[i - 1])` to maintain the largest gap found.
7. Return `maxG` after checking all consecutive pairs.

---

## ✅ Why This Works

Sorting places all array elements in monotonic order, ensuring that successive values in the array are true neighbors in numerical space. Because the maximum gap must occur between two adjacent values in sorted order, evaluating `nums[i] - nums[i - 1]` for all indices from `1` to `n - 1` checks every candidate gap and guarantees finding the maximum difference.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n log n) — Java's built-in `Arrays.sort` for primitives takes O(n log n) time, which dominates the subsequent O(n) linear scan.** |
| Space | **O(log n) — Java's `Arrays.sort` for primitive arrays uses Dual-Pivot Quicksort, which requires O(log n) auxiliary call stack space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `47 ms` |
| Memory | `90.4 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Sorting simplifies adjacent difference problems into a linear scan, though achieving true linear time requires bucket or radix sorting methods.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/maximum-gap/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
