# 🧩 2343. Query Kth Smallest Trimmed Number

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · String · Divide and Conquer · Sorting · Heap (Priority Queue) · Radix Sort · Quickselect  
> **Solutions:** 2 unique approach(es)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/query-kth-smallest-trimmed-number/)

---

## 📝 Problem

Given an array of equal-length numeric strings nums and queries of pairs [k, trim], return the original index of the k-th smallest number after trimming each string in nums to its last trim digits.

---

## 🛠️ Solutions

This folder contains **2 unique accepted implementation(s)** for the same problem. Repeated submissions of identical code are ignored automatically.

### 🧠 Solution 1 — Brute Force Simulation with Stable Sorting

> **Language:** Java
> **Runtime:** `248 ms`  
> **Memory:** `47.6 MB`

#### 💡 Intuition

Because all trimmed strings within a query have the exact same length, their lexicographical order matches their numeric order, avoiding any need to parse them into large integers. By pairing each trimmed suffix with its original index and sorting the pairs using a stable sort, equal trimmed values naturally preserve their original relative order. Processing each query independently by trimming, pairing, and sorting yields a straightforward brute-force simulation.

#### 🧠 Algorithmic Pattern

> **Brute Force Simulation with Stable Sorting**

#### 🚀 Approach

1. Initialize an integer array `res` of size `queries.length` to hold the answer for each query.
2. Iterate through each query `queries[i]`, unpacking `k = queries[i][0]` and `trim = queries[i][1]`.
3. Build a list of `Pair<String, Integer>` objects by taking the rightmost `trim` characters of each `nums[j]` using `substring(nums[j].length() - trim)` paired with original index `j`.
4. Sort the list lexicographically by the trimmed string key using `Collections.sort` and a custom comparator comparing `Pair.getKey()`.
5. Retrieve the `(k - 1)`-th element from the sorted list to get the `k`-th smallest trimmed entry.
6. Store the original index (`ele.getValue()`) into `res[i]` and return `res` after processing all queries.

#### ✅ Why This Works

Numeric strings of equal length compare lexicographically in the exact same order as their numerical values, even when leading zeros are present. Java's `Collections.sort` uses TimSort, which is stable; when two trimmed strings are identical, their relative order is left unchanged, automatically satisfying the requirement that smaller original indices take precedence in tie-breaking.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(Q * N * L * log N) — For each of the Q queries, creating N substring pairs of length up to L and sorting them using string comparisons takes O(N * L * log N) time, totaling O(Q * N * L * log N).** |
| Space | **O(Q + N * L) — The algorithm uses O(N * L) temporary memory per query to hold the N trimmed string pairs of length up to L, alongside an O(Q) output array.** |

#### 💻 Solution

[View the complete Java solution →](./solution.java)

#### 🎯 Key Takeaway

When comparing equal-length numeric strings, standard string lexicographical sorting matches integer order, and leveraging stable sort algorithms preserves original index order for tie-breaking.

---

### 🧠 Solution 2 — Radix Sort (LSD)

> **Language:** Java
> **Runtime:** `19 ms`  
> **Memory:** `47.3 MB`

#### 💡 Intuition

Trimming to the rightmost `x` digits corresponds to evaluating string sorting up to position `x` from the right. Because Radix Sort processes digits from Least Significant Digit (LSD) to Most Significant Digit (MSD) in a stable manner, the state after the `i`-th digit pass gives the exact sorted order for `trim = i` for all strings.

#### 🧠 Algorithmic Pattern

> **Radix Sort (LSD)**

#### 🚀 Approach

1. Initialize an array of indices `[0, 1, ..., N-1]` representing the original indices.
2. Perform Least Significant Digit (LSD) Radix Sort (using stable Counting Sort on digits 0-9) digit by digit from right to left (position `w-1` down to `0`).
3. After completing counting sort for digit position `i` (which corresponds to `trim = i`), store a copy of the sorted indices array.
4. For each query `[k, trim]`, directly look up the result in O(1) time using the stored indices array at depth `trim - 1` and position `k - 1`.

#### ✅ Why This Works

LSD Radix Sort is stable, meaning equal digit values retain their relative order from previous digit passes. Thus, the order after `trim` passes precisely reflects the stable sorted order of the numbers trimmed to their last `trim` digits.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(L * N + Q) — Precomputing the sorted order for all trim lengths requires L passes of counting sort over N elements, taking O(L * N) time. Each of the Q queries is then answered in O(1) time via direct array lookup, resulting in total O(L * N + Q) time.** |
| Space | **O(L * N) — Storing the permutation array of size N for each of the L possible trim lengths requires O(L * N) space.** |

#### 💻 Solution

[View the complete Java solution →](./solution-2.java)

#### 🎯 Key Takeaway

LSD Radix Sort is ideal for prefix/suffix sorting problems because its intermediate state after processing `k` digits from the right is identical to sorting by the last `k` digits.


---

## 🎯 Key Takeaway

This repository currently contains 2 unique approaches for this problem. Comparing them makes the trade-off between their time, space, and implementation ideas easier to see.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/query-kth-smallest-trimmed-number/)
- [Solutions in this folder](.)

---

⭐ Automatically synchronized from accepted LeetCode submissions.
