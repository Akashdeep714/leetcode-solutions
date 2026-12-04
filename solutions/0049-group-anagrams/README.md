# 🧩 49. Group Anagrams

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Hash Table · String · Sorting  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/group-anagrams/)

---

## 📝 Problem

Given an array of strings, group all words that are anagrams of each other together into a list of lists.

---

## 💡 Intuition

Anagrams consist of the exact same characters with identical frequencies, differing only in character order. Consequently, sorting the characters of any anagram in a group will always produce the exact same sorted string. This sorted string acts as a canonical key or unique signature for the entire anagram group. By maintaining a hash map where this sorted signature maps to a list of original words, we can group all matching anagrams together efficiently in a single pass.

---

## 🧠 Algorithmic Pattern

> **Hash Table & String Sorting**

---

## 🚀 Approach

1. Initialize a hash map named `map` to map sorted canonical string keys to lists of original strings, and create an empty result list `ls`.
2. Iterate through each string `str` in the input array `strs`.
3. Convert `str` into a character array `ca` and sort it in ascending order using `Arrays.sort(ca)`.
4. Construct a new String `key` from the sorted character array `ca`.
5. Check if `key` exists in `map`; if absent, instantiate and insert a new `ArrayList` associated with `key`.
6. Append the original `str` to the list corresponding to `key` in `map`.
7. Iterate over the entries in `map` and collect each list of anagrams into the result list `ls`.
8. Return `ls` containing all grouped anagrams.

---

## ✅ Why This Works

Sorting a string produces a unique representation based solely on its character composition. Two strings are anagrams if and only if their sorted character sequences are identical. By using the sorted sequence as a key in a hash map, every string is routed to the exact bucket corresponding to its anagram group, ensuring both completeness (all anagrams share the same key) and correctness (non-anagrams yield different keys).

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(N * K log K) — For N strings of maximum length K, sorting each string takes O(K log K) time, resulting in an overall runtime of O(N * K log K).** |
| Space | **O(N * K) — The hash map and result list store all N strings of length up to K, requiring O(N * K) space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `8 ms` |
| Memory | `49.1 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Using a normalized canonical representation (such as a sorted string) as a hash map key is a standard, powerful technique for grouping items that share an equivalence relation.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/group-anagrams/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
