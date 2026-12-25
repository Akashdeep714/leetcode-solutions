# 🧩 1200. Minimum Absolute Difference

> **Difficulty:** 🟢 Easy  
> **Topics:** Array · Sorting  
> **Solutions:** 2 unique approach(es)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/minimum-absolute-difference/)

---

## 📝 Problem

Find all pairs of elements with the minimum absolute difference in an array of distinct integers, returning them in ascending order.

---

## 🛠️ Solutions

This folder contains **2 unique accepted implementation(s)** for the same problem. Repeated submissions of identical code are ignored automatically.

### 🧠 Solution 1 — Sorting & Adjacent Scanning

> **Language:** Java
> **Runtime:** `21 ms`  
> **Memory:** `63.3 MB`

#### 💡 Intuition

The absolute difference between any two numbers is minimized when the numbers are as close to each other as possible on the number line. Sorting the array places adjacent elements closest to each other, meaning the minimum absolute difference in the entire array must exist between a pair of consecutive elements in the sorted array.

#### 🧠 Algorithmic Pattern

> **Sorting & Adjacent Scanning**

#### 🚀 Approach

1. Sort the array in ascending order using Java's built-in sorting method.
2. Iterate through adjacent consecutive elements (arr[i] and arr[i-1]) to compute the overall minimum absolute difference.
3. Iterate through adjacent elements again (or maintain dynamically) to collect all adjacent pairs whose difference matches the minimum difference.
4. Return the resulting list of paired elements.

#### ✅ Why This Works

In a sorted array, for any indices i < j < k, the difference arr[k] - arr[i] is strictly greater than or equal to arr[j] - arr[i] and arr[k] - arr[j]. Therefore, non-adjacent elements can never have a smaller absolute difference than the adjacent elements between them. Checking only adjacent pairs in sorted order guarantees finding all minimal difference pairs.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(N log N) — Sorting the array of size N takes O(N log N) time. The subsequent scan(s) over adjacent elements take O(N) time. The overall time complexity is dominated by sorting, yielding O(N log N).** |
| Space | **O(N) — Java's primitive array sort (Dual-Pivot Quicksort) requires O(log N) auxiliary space for the call stack. The output list requires up to O(N) space to store the pair results.** |

#### 💻 Solution

[View the complete Java solution →](./solution.java)

#### 🎯 Key Takeaway

Sorting reduces an O(N^2) search across all pair combinations into an O(N) linear scan over adjacent elements, taking advantage of ordering properties.

---

### 🧠 Solution 2 — Counting Sort / Frequency Array

> **Language:** Java
> **Runtime:** `24 ms`  
> **Memory:** `85.4 MB`

#### 💡 Intuition

If the range of numbers $K = \max(arr) - \min(arr)$ is reasonable, we can achieve implicit sorting without comparisons by using a counting array. Marking present numbers in an array automatically maintains sorted order via array indices.

#### 🧠 Algorithmic Pattern

> **Counting Sort / Frequency Array**

#### 🚀 Approach

1. Find the minimum and maximum values in `arr` to determine the value range and calculate a shifting offset (`shift = min`).
2. Create a boolean/count array of size `max - min + 1` and mark indices corresponding to numbers present in `arr` (`counts[num - shift] = 1`).
3. Iterate linearly through the count array index by index. Maintain a variable `prev` tracking the index of the previously seen number.
4. For each present number `curr`, calculate the difference `diff = curr - prev`. Update `minDiff` and rebuild/append pairs accordingly.
5. Convert index offsets back to original numbers (`curr + shift`, `prev + shift`) when building the output pairs.

#### ✅ Why This Works

Traversing the boolean array sequentially encounters numbers in strict numerical order without performing $O(n \log n)$ comparison operations. Consecutive non-zero entries in this boolean array yield adjacent numbers in sorted order.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n + K) — Finding min and max values takes $O(n)$ time. Populating the counting array takes $O(n)$ time. Iterating through the counting array takes $O(K)$ time where $K = \max(arr) - \min(arr)$. Overall time complexity is $O(n + K)$.** |
| Space | **O(K) — Allocates an auxiliary `counts` array of size $K + 1$ where $K = \max(arr) - \min(arr)$, yielding $O(K)$ auxiliary space complexity.** |

#### 💻 Solution

[View the complete Java solution →](./solution-2.java)

#### 🎯 Key Takeaway

When input value ranges $K = \max - \min$ are limited, counting sort achieves linear time sorting by trading space for speed.


---

## 🎯 Key Takeaway

This repository currently contains 2 unique approaches for this problem. Comparing them makes the trade-off between their time, space, and implementation ideas easier to see.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/minimum-absolute-difference/)
- [Solutions in this folder](.)

---

⭐ Automatically synchronized from accepted LeetCode submissions.
