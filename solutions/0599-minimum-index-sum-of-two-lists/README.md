# 🧩 599. Minimum Index Sum of Two Lists

> **Difficulty:** 🟢 Easy  
> **Topics:** Array · Hash Table · String  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/minimum-index-sum-of-two-lists/)

---

## 📝 Problem

Given two lists of unique strings, find all common strings that achieve the minimum sum of their indices in the two lists.

---

## 💡 Intuition

To find common strings and their index sums efficiently without a quadratic nested loop, we can store each string from the first list along with its index in a hash map. As we iterate through the second list, any string present in the hash map represents a common entry. By keeping track of the running minimum index sum, we can clear and reset our result list whenever a strictly smaller index sum is discovered, or append to it whenever an index sum matches the current minimum.

---

## 🧠 Algorithmic Pattern

> **Hash Table**

---

## 🚀 Approach

1. Initialize an empty `HashMap<String, Integer>` named `map` to map each string from `list1` to its index, and an `ArrayList<String>` named `result` to collect the common strings with the minimum index sum.
2. Iterate through `list1` using index `i` from `0` to `list1.length - 1` and insert each string and its index into `map`.
3. Initialize `minIndex` to `Integer.MAX_VALUE` to keep track of the lowest index sum found.
4. Iterate through `list2` using index `i` from `0` to `list2.length - 1`.
5. For each `list2[i]`, check if it exists in `map`. If found, calculate the index sum as `i + map.get(list2[i])`.
6. If the index sum is strictly less than `minIndex`, update `minIndex` to this new sum, reset `result` by creating a new `ArrayList`, and add `list2[i]` to `result`.
7. If the index sum is equal to `minIndex`, append `list2[i]` to `result`.
8. Copy the elements of `result` into a String array `ans` and return it.

---

## ✅ Why This Works

By mapping each string of `list1` to its index, checking if a string in `list2` is common takes average $O(1)$ time. Updating `minIndex` dynamically ensures that whenever a common string with a lower index sum is found, all previously saved strings with higher index sums are discarded by reinitializing `result`. Thus, after a single traversal of `list2`, `result` holds all common strings matching the minimal index sum.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n + m) — Populating the hash map takes $O(n)$ time for `list1` of length $n$, and searching each string of `list2` of length $m$ in the map takes $O(m)$ average time for strings of bounded length.** |
| Space | **O(n) — The hash map stores all $n$ strings and indices from `list1`, while the result list stores at most $\min(n, m)$ strings.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `10 ms` |
| Memory | `47.2 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Using a hash table to map elements to their indices enables single-pass intersection checks and running minimum tracking in linear time.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/minimum-index-sum-of-two-lists/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
