# 🧩 658. Find K Closest Elements

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Two Pointers · Binary Search · Sliding Window · Sorting · Heap (Priority Queue)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/find-k-closest-elements/)

---

## 📝 Problem

Find k closest integers to a target value x from a sorted array arr, maintaining ascending order and prioritizing smaller values when distances are equal.

---

## 💡 Intuition

Because the array is already sorted, the elements closest to x will form a contiguous window around x's position. We can use binary search to locate the first element greater than or equal to x, setting up a pivot point. From this pivot, two pointers move outward to greedily select the closest available element at each step. By preferring the left pointer when absolute differences are equal, we automatically satisfy the tie-breaking rule that smaller values are preferred.

---

## 🧠 Algorithmic Pattern

> **Binary Search + Two Pointers**

---

## 🚀 Approach

1. Check if k equals arr.length; if so, copy all array elements directly into the result list and return.
2. Perform binary search with left initialized to 0 and right to arr.length to find the first index where arr[mid] >= x.
3. Set left = right - 1, establishing two pointers where left points to the largest element smaller than x and right points to the smallest element greater than or equal to x.
4. Loop k times to expand the window: if left is out of bounds (-1), increment right; if right is out of bounds (arr.length), decrement left; otherwise, compare absolute differences |arr[right] - x| and |arr[left] - x|.
5. If arr[right] is strictly closer to x, increment right; otherwise (if arr[left] is closer or equal), decrement left.
6. After selecting k elements, iterate from index left + 1 to right - 1 and append each element to the result list res.

---

## ✅ Why This Works

Binary search correctly identifies the insertion index for x, ensuring the two pointers start at the elements closest to x. In each iteration, comparing the elements at left and right ensures that the next closest element is added to the selection. The non-strict inequality in the comparison defaults to decrementing left when distances are equal, preserving the requirement that smaller numbers win ties. Expanding outward exactly k times grows the window to contain the k overall closest elements.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log n + k) — Binary search finds the starting position in O(log n) time, and expanding the two pointers k times followed by copying elements to the output list takes O(k) time.** |
| Space | **O(k) — The algorithm uses O(k) space to store and return the list of k closest elements.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `5 ms` |
| Memory | `47.5 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

When finding k closest elements in a sorted array, locate the target's position using binary search and then expand outward using two pointers in O(log n + k) time.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/find-k-closest-elements/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
