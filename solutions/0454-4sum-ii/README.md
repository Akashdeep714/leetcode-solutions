# 🧩 454. 4Sum II

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Hash Table  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/4sum-ii/)

---

## 📝 Problem

Given four integer arrays of length n, find the number of tuples (i, j, k, l) such that the sum of elements nums1[i] + nums2[j] + nums3[k] + nums4[l] equals 0.

---

## 💡 Intuition

Checking all possible combinations across four arrays directly requires four nested loops, resulting in an O(n^4) brute-force time complexity. We can optimize this by algebraically rewriting the equation nums1[i] + nums2[j] + nums3[k] + nums4[l] = 0 as (nums1[i] + nums2[j]) = -(nums3[k] + nums4[l]). This allows us to divide the four arrays into two pairs. By computing all pairwise sums of the first two arrays and storing their frequencies in a hash map, we can then iterate through all pairwise sums of the remaining two arrays and look up how many times the target complement appears. This reduces the problem complexity from O(n^4) down to O(n^2).

---

## 🧠 Algorithmic Pattern

> **Hash Table**

---

## 🚀 Approach

1. Initialize a hash map `map` to store each sum of elements from `nums1` and `nums2` as keys and their frequency of occurrence as values.
2. Use a nested loop to iterate through every element `a` in `nums1` and `b` in `nums2`, calculating `key = a + b` and incrementing its frequency in `map` using `map.put(key, map.getOrDefault(key, 0) + 1)`.
3. Initialize an integer counter `count` to 0 to keep track of total valid tuples.
4. Use a second nested loop to iterate through every element `c` in `nums3` and `d` in `nums4`.
5. For each pair `(c, d)`, compute the required complement `key = -1 * (c + d)`.
6. Look up `key` in `map` using `map.getOrDefault(key, 0)` and add the resulting frequency to `count`.
7. Return `count` after evaluating all pairs from `nums3` and `nums4`.

---

## ✅ Why This Works

The equality a + b + c + d = 0 holds if and only if a + b = -(c + d). By precomputing the frequency of every sum (a + b) from `nums1` and `nums2` in a hash map, we effectively index all left-hand sides of the equation. When iterating over all pairs (c, d) from `nums3` and `nums4`, the complement -(c + d) represents the exact value needed from `nums1` + `nums2` to complete a sum of zero. Adding the hash map lookup count for this complement for every pair (c, d) guarantees that every valid tuple (i, j, k, l) is counted exactly once.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n^2) — Generating all pair sums for the first two arrays takes O(n^2) time, and checking all pair sums for the last two arrays also takes O(n^2) time, giving an overall time complexity of O(n^2).** |
| Space | **O(n^2) — The hash map can store up to n * n = n^2 unique sum keys from all possible combinations of elements in `nums1` and `nums2`.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `112 ms` |
| Memory | `46.8 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When solving multi-variable sum problems, splitting the variables into smaller groups (e.g., rewriting a + b + c + d = 0 as a + b = -(c + d)) allows you to use a hash map to trade space for a significant reduction in time complexity.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/4sum-ii/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
