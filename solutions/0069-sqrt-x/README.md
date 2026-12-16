# 🧩 69. Sqrt(x)

> **Difficulty:** 🟢 Easy  
> **Topics:** Math · Binary Search · Newton's Method  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/sqrtx/)

---

## 📝 Problem

Compute and return the integer square root of a non-negative integer x, rounded down to the nearest integer, without using built-in exponent functions.

---

## 💡 Intuition

The square root of a non-negative integer x must lie in the discrete range [0, x]. Because the squaring function is monotonically increasing for positive integers, we can use binary search over the range [1, x] to find the largest integer whose square is less than or equal to x. Casting the product of the midpoint with itself to a 64-bit integer (`long`) avoids arithmetic overflow when searching large ranges.

---

## 🧠 Algorithmic Pattern

> **Binary Search**

---

## 🚀 Approach

1. Check for the edge case where `x == 0` and immediately return `0`.
2. Initialize binary search boundaries `left = 1` and `right = x`, along with a variable `result = 1` to track the floor of the square root.
3. Perform a `while` loop while `left <= right`.
4. Calculate the middle element using `mid = left + (right - left) / 2` to prevent overflow during addition.
5. Compute the square of `mid` as a 64-bit integer using `long sqrd = (long) mid * mid`.
6. If `sqrd == x`, return `mid` directly because an exact integer square root has been found.
7. If `sqrd < x`, record `mid` as the current best answer in `result` and search the right half by setting `left = mid + 1`.
8. If `sqrd > x`, search the left half by setting `right = mid - 1`.
9. Return `result` after the search space is exhausted.

---

## ✅ Why This Works

Because $f(m) = m^2$ is strictly increasing for positive values, any integer $m$ where $m^2 > x$ eliminates $m$ and all larger integers from being the floor square root. Conversely, if $m^2 < x$, $m$ is a valid lower bound candidate for $\lfloor \sqrt{x} \rfloor$. By continuously halving the range and storing the largest $m$ satisfying $m^2 \le x$, binary search guarantees finding the correct rounded-down integer square root.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(log x) — The binary search reduces the range of candidate integers `[1, x]` by half in each iteration, resulting in at most O(log x) iterations.** |
| Space | **O(1) — The solution only uses a constant number of 32-bit and 64-bit integer variables (`left`, `right`, `result`, `mid`, `sqrd`), consuming O(1) extra space.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `2 ms` |
| Memory | `42.2 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Binary search is applicable beyond sorted arrays; it can search any monotonic function over a bounded range of numbers. When working with arithmetic operations inside binary search loops, casting to 64-bit integers (`long`) prevents arithmetic overflow.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/sqrtx/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
