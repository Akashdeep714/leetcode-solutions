# 🧩 219. Contains Duplicate II

> **Difficulty:** 🟢 Easy  
> **Topics:** Array · Hash Table · Sliding Window  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/contains-duplicate-ii/)

---

## 📝 Problem

Determine if an array nums contains two equal elements at distinct indices i and j such that the absolute difference between their indices is at most k.

---

## 💡 Intuition

To determine if a duplicate element exists within distance k, we only need to compare each element with its most recent occurrence. As we iterate through the array from left to right, storing the latest index of each number in a hash map allows us to check the smallest distance to a previously seen duplicate in constant time. If the distance between the current index and the recorded index is at most k, we immediately confirm a valid pair. Updating the map with the current index on every step ensures that subsequent checks for that same value always use the closest possible previous index.

---

## 🧠 Algorithmic Pattern

> **Hash Table**

---

## 🚀 Approach

1. Initialize an empty hash map `map` to store each element of `nums` as a key and its most recent index as the value.
2. Loop through the array `nums` using an index variable `i` from `0` to `nums.length - 1`.
3. For the current element `nums[i]`, check if it already exists as a key in `map`.
4. If `nums[i]` exists in `map`, retrieve its previous index and compute the difference `diff = i - map.get(nums[i])`.
5. Check if `diff <= k`; if it is, return `true` immediately.
6. Insert or update the entry `(nums[i], i)` in `map` so it stores the most recent index of `nums[i]`.
7. If the loop finishes without finding any duplicate pair satisfying `diff <= k`, return `false`.

---

## ✅ Why This Works

Because the loop moves monotonically from left to right, `map.get(nums[i])` always retrieves the nearest prior index of `nums[i]`. Thus, `i - map.get(nums[i])` yields the minimal index difference between the current position and any previous occurrence of that value. If this minimal difference exceeds `k`, no older occurrence of the same value could satisfy the distance bound either, guaranteeing that checking only the most recent occurrence is necessary and sufficient.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — We perform a single pass over the array of length n, executing average O(1) hash map operations at each element.** |
| Space | **O(n) — In the worst case where all elements in nums are distinct, the hash map will store up to n key-value pairs.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `30 ms` |
| Memory | `124.2 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Using a hash map to map values to their most recent indices allows instant lookup of the smallest index distance between duplicate elements during a single linear scan.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/contains-duplicate-ii/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
