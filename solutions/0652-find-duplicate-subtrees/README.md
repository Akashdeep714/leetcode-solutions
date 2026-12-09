# 🧩 652. Find Duplicate Subtrees

> **Difficulty:** 🟡 Medium  
> **Topics:** Hash Table · Tree · Depth-First Search · Binary Tree  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/find-duplicate-subtrees/)

---

## 📝 Problem

Identify and return the root nodes of all duplicate subtrees in a given binary tree.

---

## 💡 Intuition

Two subtrees are identical if and only if their structure and node values match completely. By performing a bottom-up (post-order) depth-first traversal, we can serialize every subtree into a unique string representation. A hash map tracks how many times each string representation has been encountered, allowing us to identify duplicate subtrees the second time they appear.

---

## 🧠 Algorithmic Pattern

> **Tree Serialization with Hash Map Frequency Tracking**

---

## 🚀 Approach

1. Perform a post-order depth-first traversal starting from the root.
2. For null nodes, return an empty string to represent empty leaves.
3. Recursively obtain serialized string keys for the left and right subtrees.
4. Construct a unique serialized string for the current node as '(' + left_key + ')' + val + '(' + right_key + ')'.
5. Increment the frequency count of this serialized string in a hash map.
6. If the frequency count reaches exactly 2, add the current node to the result list.

---

## ✅ Why This Works

The string serialization uniquely identifies the structure and values of every subtree. Checking for a frequency count of exactly 2 ensures each duplicate subtree class is added to the result list exactly once without duplicate entries.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(N^2) — In the worst-case scenario (e.g., a heavily skewed tree), constructing string keys of length O(N) at each node takes O(N) time per node across N nodes, resulting in O(N^2) time complexity.** |
| Space | **O(N^2) — The recursion stack requires O(H) space where H is the height of the tree. Additionally, storing serialized strings in the hash map can take up to O(N^2) total characters in the worst-case skewed tree.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `20 ms` |
| Memory | `58 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Tree problems requiring global structural comparisons can often be solved by serializing subtrees into unique keys bottom-up and storing occurrences in a hash map.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/find-duplicate-subtrees/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
