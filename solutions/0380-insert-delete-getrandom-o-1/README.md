# 🧩 380. Insert Delete GetRandom O(1)

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Hash Table · Math · Design · Randomized  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/insert-delete-getrandom-o1/)

---

## 📝 Problem

Design a class RandomizedSet that supports insert, remove, and getRandom operations, each operating in average O(1) time complexity.

---

## 💡 Intuition

To return a random element in O(1) time with equal probability, we need indexed elements stored contiguously in an array so we can sample a random index using rand.nextInt(size). However, removing an arbitrary element from an array takes O(N) time because elements must be shifted. We can bypass this bottleneck by using a Hash Map to store each value alongside its index in the array. When deleting an element, instead of shifting elements, we swap the target element with the last element in the array, update the last element's index in the Hash Map, and then remove the last element in O(1) time.

---

## 🧠 Algorithmic Pattern

> **Hash Map + Dynamic Array (Swap with Last)**

---

## 🚀 Approach

1. Initialize map (stores value -> array index mapping), list (stores values contiguously), and rand (Random instance) in the constructor.
2. For insert(val), check if map contains val. If present, return false.
3. If val is new, put map.put(val, list.size()) to record its future position, append val to the end of list, and return true.
4. For remove(val), check if map contains val. If absent, return false.
5. Retrieve idx of val from map and identify lastEle at index lastIdx = list.size() - 1.
6. Overwrite list.get(idx) with lastEle using list.set(idx, lastEle), pop the last element from list, and remove val from map.
7. If idx != lastIdx, update map.put(lastEle, idx) to reflect the new position of the swapped element, then return true.
8. For getRandom(), generate a random integer idx in the range [0, list.size() - 1] using rand.nextInt(list.size()) and return list.get(idx).

---

## ✅ Why This Works

The dynamic array keeps elements in contiguous memory from index 0 to size - 1, which guarantees that picking a uniform random index via rand.nextInt(size) returns any stored element with equal probability 1 / N. Overwriting the removed value's position with the last element preserves contiguous layout without requiring shifts, keeping both removal and index maintenance in O(1) average time.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(1) — All operations—insertions, index lookups, array appends, index swaps, array pops, and random index generation—run in average O(1) time.** |
| Space | **O(n) — The Hash Map and dynamic array together store at most n unique elements currently present in the set.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `24 ms` |
| Memory | `100 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

To achieve O(1) random selection alongside O(1) insertion and deletion, pair a Hash Map for fast index lookup with a dynamic array, and handle deletions by swapping the target element with the array's last element before removal.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/insert-delete-getrandom-o1/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
