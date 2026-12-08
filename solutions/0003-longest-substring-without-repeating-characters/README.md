# 🧩 3. Longest Substring Without Repeating Characters

> **Difficulty:** 🟡 Medium  
> **Topics:** Hash Table · String · Sliding Window  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

---

## 📝 Problem

Find the length of the longest contiguous substring in a given string without any duplicate characters.

---

## 💡 Intuition

To find the longest substring without repeating characters, we can expand a window to the right until a duplicate character is encountered. Instead of shrinking the window's left boundary one step at a time, we can map each character to its most recently seen index in a hash map. When a repeating character is found, if its previous index lies within our current window, we can instantly jump the left boundary directly past that previous occurrence.

---

## 🧠 Algorithmic Pattern

> **Sliding Window**

---

## 🚀 Approach

1. Initialize two pointers, `left = 0` and `right = 0`, a variable `maxLen = 0` to store the maximum substring length, and a hash map `map` to store characters and their latest indices.
2. Iterate through the string with the `right` pointer, retrieving `currChar = s.charAt(right)` at each step.
3. If `currChar` exists in `map`, retrieve its previous index `currCharIdx`. If `currCharIdx >= left`, update `left = currCharIdx + 1` to move the left boundary past the duplicate.
4. Update `maxLen` with `Math.max(maxLen, right - left + 1)` to capture the maximum valid window length found so far.
5. Insert or update the entry for `currChar` in `map` with the current index `right`.
6. Increment `right` by 1 and repeat until the end of the string, then return `maxLen`.

---

## ✅ Why This Works

The window `[left, right]` maintains the invariant that all characters within it are unique. When `currChar` at index `right` matches an earlier character at index `currCharIdx`, any window starting at or before `currCharIdx` would contain a duplicate. Jumping `left` to `currCharIdx + 1` is the minimal shift needed to restore uniqueness without skipping any potentially longer valid substrings.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — The right pointer traverses the string of length n exactly once, and hash map lookups and updates take O(1) time on average.** |
| Space | **O(n) — The hash map stores at most O(n) unique characters and their indices, bounded by the size of the character set.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `37 ms` |
| Memory | `47.4 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Storing each character's latest index in a hash map allows a sliding window to jump its left pointer directly past duplicates in O(1) time instead of shrinking step-by-step.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
