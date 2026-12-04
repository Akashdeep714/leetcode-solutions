# 🧩 771. Jewels and Stones

> **Difficulty:** 🟢 Easy  
> **Topics:** Hash Table · String  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/jewels-and-stones/)

---

## 📝 Problem

Count how many characters in a given string stones match any character present in another string jewels, considering case sensitivity.

---

## 💡 Intuition

Checking whether each stone exists in the jewels string using direct string searching would require linear time per stone, resulting in a quadratic time complexity. By storing all jewel characters in a hash set first, membership checks are reduced to average constant time O(1). This allows us to count all valid jewels across the stones in a single linear pass.

---

## 🧠 Algorithmic Pattern

> **Hash Table**

---

## 🚀 Approach

1. Initialize an empty HashSet of characters named set.
2. Convert the jewels string into a character array and iterate through it, adding each character c into set.
3. Initialize an integer counter count to 0 to keep track of total jewels found.
4. Convert the stones string into a character array and iterate through each character stone.
5. For each stone, check if set.contains(stone) evaluates to true.
6. If the stone is found in set, increment count by 1.
7. Return count after iterating through all characters in stones.

---

## ✅ Why This Works

A HashSet relies on hashing to perform element insertions and lookups in average O(1) time. By pre-populating the set with characters from jewels, every subsequent stone check occurs independently and instantaneously. Incrementing count only when a stone exists in the set guarantees an accurate total count of jewel occurrences.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n + m) — Populating the set takes O(n) average time for jewels of length n, and checking each character in stones of length m takes O(1) average time per lookup, leading to O(n + m) overall time.** |
| Space | **O(n) — The hash set stores up to n distinct characters from the jewels string, requiring O(n) auxiliary space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `1 ms` |
| Memory | `43 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Using a Hash Set to store target elements converts repetitive search operations from O(N) linear scans into O(1) average lookups, reducing the overall complexity of element matching from O(N × M) to O(N + M).

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/jewels-and-stones/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
