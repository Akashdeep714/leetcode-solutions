# 🧩 2343. Query Kth Smallest Trimmed Number

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · String · Divide and Conquer · Sorting · Heap (Priority Queue) · Radix Sort · Quickselect  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/query-kth-smallest-trimmed-number/)

---

## 📝 Problem

Given an array of equal-length numeric strings nums and queries of pairs [k, trim], return the original index of the k-th smallest number after trimming each string in nums to its last trim digits.

---

## 💡 Intuition

Because all trimmed strings within a query have the exact same length, their lexicographical order matches their numeric order, avoiding any need to parse them into large integers. By pairing each trimmed suffix with its original index and sorting the pairs using a stable sort, equal trimmed values naturally preserve their original relative order. Processing each query independently by trimming, pairing, and sorting yields a straightforward brute-force simulation.

---

## 🧠 Algorithmic Pattern

> **Brute Force Simulation with Stable Sorting**

---

## 🚀 Approach

1. Initialize an integer array `res` of size `queries.length` to hold the answer for each query.
2. Iterate through each query `queries[i]`, unpacking `k = queries[i][0]` and `trim = queries[i][1]`.
3. Build a list of `Pair<String, Integer>` objects by taking the rightmost `trim` characters of each `nums[j]` using `substring(nums[j].length() - trim)` paired with original index `j`.
4. Sort the list lexicographically by the trimmed string key using `Collections.sort` and a custom comparator comparing `Pair.getKey()`.
5. Retrieve the `(k - 1)`-th element from the sorted list to get the `k`-th smallest trimmed entry.
6. Store the original index (`ele.getValue()`) into `res[i]` and return `res` after processing all queries.

---

## ✅ Why This Works

Numeric strings of equal length compare lexicographically in the exact same order as their numerical values, even when leading zeros are present. Java's `Collections.sort` uses TimSort, which is stable; when two trimmed strings are identical, their relative order is left unchanged, automatically satisfying the requirement that smaller original indices take precedence in tie-breaking.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(Q * N * L * log N) — For each of the Q queries, creating N substring pairs of length up to L and sorting them using string comparisons takes O(N * L * log N) time, totaling O(Q * N * L * log N).** |
| Space | **O(Q + N * L) — The algorithm uses O(N * L) temporary memory per query to hold the N trimmed string pairs of length up to L, alongside an O(Q) output array.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `248 ms` |
| Memory | `47.6 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When comparing equal-length numeric strings, standard string lexicographical sorting matches integer order, and leveraging stable sort algorithms preserves original index order for tie-breaking.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/query-kth-smallest-trimmed-number/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
