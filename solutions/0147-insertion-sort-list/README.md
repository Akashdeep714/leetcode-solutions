# 🧩 147. Insertion Sort List

> **Difficulty:** 🟡 Medium  
> **Topics:** Linked List · Sorting  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/insertion-sort-list/)

---

## 📝 Problem

Sort a singly linked list in ascending order using insertion sort and return the head of the sorted list.

---

## 💡 Intuition

Insertion sort builds a sorted list one node at a time by extracting elements from the unsorted input and placing them into their correct positions in the sorted output. Unlike array-based insertion sort, which requires shifting elements, linked lists allow insertion in O(1) time once the correct location is found simply by rewiring pointers. Using a dummy sentinel node for the sorted output avoids special edge cases when inserting a new minimum element at the head.

---

## 🧠 Algorithmic Pattern

> **Insertion Sort on Linked List**

---

## 🚀 Approach

1. Create a sentinel `dummy` node to serve as the start of the newly built sorted list.
2. Initialize a pointer `curr` to `head` to track the node being processed from the original list.
3. Iterate through the original list using a `while(curr != null)` loop.
4. Inside the loop, set `p = dummy` and `c = dummy.next` to search the sorted list for `curr`'s insertion position.
5. Advance `p` and `c` simultaneously while `c` is not null and `c.val <= curr.val`.
6. Save `curr.next` in a temporary variable `next` to avoid losing reference to the remaining unsorted list.
7. Splice `curr` into the sorted list by setting `curr.next = c` and `p.next = curr`.
8. Advance `curr` to `next` and repeat until all nodes are processed, then return `dummy.next`.

---

## ✅ Why This Works

The algorithm maintains the invariant that the sublist anchored at `dummy.next` remains strictly sorted after every iteration. For each node `curr`, the inner loop finds adjacent nodes `p` and `c` such that `p.val <= curr.val` and `c == null` or `c.val > curr.val`. Splicing `curr` between `p` and `c` preserves ascending order without altering the relative placement of other nodes, guaranteeing a fully sorted list once `curr` reaches `null`.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n^2) — In the worst case (e.g., a reverse-sorted list), inserting the i-th node requires scanning all i - 1 previously inserted nodes, resulting in O(n^2) total comparisons.** |
| Space | **O(1) — The sorting is performed in-place by re-linking existing node pointers, requiring only a constant number of auxiliary pointer variables.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `18 ms` |
| Memory | `45.7 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Using a dummy sentinel node eliminates edge-case checks for inserting at the front of a linked list, allowing clean pointer manipulation for in-place structural modifications.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/insertion-sort-list/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
