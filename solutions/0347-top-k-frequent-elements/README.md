# 🧩 347. Top K Frequent Elements

> **Difficulty:** 🟡 Medium  
> **Topics:** Array · Hash Table · Divide and Conquer · Sorting · Heap (Priority Queue) · Bucket Sort · Counting · Quickselect  
> **Solutions:** 2 unique approach(es)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/top-k-frequent-elements/)

---

## 📝 Problem

Given an integer array nums and an integer k, return the k most frequent elements in any order.

---

## 🛠️ Solutions

This folder contains **2 unique accepted implementation(s)** for the same problem. Repeated submissions of identical code are ignored automatically.

### 🧠 Solution 1 — Hash Map + Min-Heap

> **Language:** Java
> **Runtime:** `16 ms`  
> **Memory:** `46.8 MB`

#### 💡 Intuition

To find the k most frequent numbers, we first need to count how many times each number appears using a hash map. Instead of sorting all unique elements by frequency, we can maintain a min-heap bounded to size k. By ordering elements in the heap by their mapped frequencies, the element with the lowest frequency among the candidates remains at the top. Whenever the heap size exceeds k, popping the top element discards the element with the smallest frequency seen so far. After examining all unique numbers, the heap naturally retains only the k elements with the highest frequencies.

#### 🧠 Algorithmic Pattern

> **Hash Map + Min-Heap**

#### 🚀 Approach

1. Iterate through nums and populate a HashMap named map to store each number and its occurrence count.
2. Initialize a PriorityQueue named heap configured as a min-heap using a custom comparator (e1, e2) -> map.get(e1) - map.get(e2) that sorts numbers by frequency in ascending order.
3. Iterate through each unique element in map.keySet().
4. Add each unique element to heap, and if heap.size() exceeds k, immediately call heap.poll() to evict the element with the lowest frequency.
5. Allocate an integer array res of size k.
6. Extract all k elements remaining in heap into res and return the result array.

#### ✅ Why This Works

The min-heap enforces an invariant where it stores at most k elements, with the top element always representing the lowest frequency currently in the heap. Whenever a (k + 1)-th element is added, polling the min-heap immediately discards the element with the lowest frequency among the set. Once all unique elements from the hash map are processed, the elements remaining in the min-heap are guaranteed to be the k elements with the highest overall frequencies.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n log k) — Populating the frequency map takes O(n) time, and inserting each of the unique elements into a heap of size at most k takes O(n log k) time in the worst case.** |
| Space | **O(n) — The hash map stores up to n unique elements and the priority queue holds at most k + 1 elements, requiring O(n) space overall.** |

#### 💻 Solution

[View the complete Java solution →](./solution.java)

#### 🎯 Key Takeaway

When finding the top k elements by a specific property, pairing a Hash Map for counting with a bounded Min-Heap of size k keeps the time complexity down to O(n log k) by evicting low-ranked candidates on the fly.

---

### 🧠 Solution 2 — Bucket Sort

> **Language:** Java
> **Runtime:** `18 ms`  
> **Memory:** `46.9 MB`

#### 💡 Intuition

The maximum possible frequency of any element in an array of size n is n. By treating frequencies as array indices (buckets), we can bucket-sort elements by frequency and iterate backwards from the highest frequency to collect the top k elements in linear time.

#### 🧠 Algorithmic Pattern

> **Bucket Sort**

#### 🚀 Approach

1. Count element frequencies using a HashMap while tracking the maximum frequency observed.
2. Create an array of buckets (lists) of size `maxFrequency + 1`, where index `i` stores all numbers with frequency `i`.
3. Populate the buckets with numbers according to their frequency from the map.
4. Iterate through the bucket array from highest frequency down to 1, collecting elements until k elements are retrieved.

#### ✅ Why This Works

Because frequencies are discrete integer values bounded between 1 and n, bucket indexing sorts unique elements by frequency in O(n) time without comparison sorting.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — Building the frequency map takes O(n) time. Populating the bucket array takes O(u) time for u unique numbers. Iterating backwards through buckets takes O(n) time total. Overall time complexity is linear O(n).** |
| Space | **O(n) — The HashMap uses O(u) space and the bucket array uses O(n) space to store lists holding at most n total elements across all buckets. Total auxiliary space is O(n).** |

#### 💻 Solution

[View the complete Java solution →](./solution-2.java)

#### 🎯 Key Takeaway

When sorting elements by bounded integer frequencies (where frequency <= n), Bucket Sort achieves true linear O(n) time.


---

## 🎯 Key Takeaway

This repository currently contains 2 unique approaches for this problem. Comparing them makes the trade-off between their time, space, and implementation ideas easier to see.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/top-k-frequent-elements/)
- [Solutions in this folder](.)

---

⭐ Automatically synchronized from accepted LeetCode submissions.
