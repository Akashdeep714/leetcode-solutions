# 🧩 278. First Bad Version

> **Difficulty:** 🟢 Easy  
> **Topics:** Binary Search · Interactive  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/first-bad-version/)

---

## 📝 Problem

Find the minimum version index in the range [1, n] that returns true for isBadVersion(version).

---

## 💡 Intuition

Because any version after a bad version is also bad, the version statuses form a monotonic sequence of `[false, false, ..., true, true]`. This allows us to apply binary search to find the first `true` transition point efficiently.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Initialize pointers `left = 1` and `right = n` defining the search space.
2. Calculate `mid = left + (right - left) / 2` in each iteration to prevent integer overflow.
3. Check `isBadVersion(mid)`: if true, record `mid` as the potential first bad version and move `right = mid - 1` to search for an earlier bad version.
4. If false, the first bad version must be strictly after `mid`, so move `left = mid + 1`.
5. Return the recorded first bad version once the loop terminates.

---

## ✅ Why This Works

By halving the search space at each step based on the outcome of `isBadVersion(mid)`, we narrow down to the boundary between good and bad versions in logarithmic steps without missing the first bad version.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n) — The search interval of size n is halved with each API call, requiring at most O(log n) calls to `isBadVersion`.** |
| Space | **O(1) — The algorithm only tracks scalar variables (`left`, `right`, `mid`), operating in O(1) auxiliary space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `14 ms` |
| Memory | `41.4 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When searching for a transition boundary in a monotonic space (e.g. false to true), binary search minimizes API calls down to O(log n).

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/first-bad-version/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
