# 🧩 412. Fizz Buzz

> **Difficulty:** 🟢 Easy  
> **Topics:** Math · String · Simulation  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/fizz-buzz/)

---

## 📝 Problem

Generate a 1-indexed list of strings for numbers from 1 to n, replacing multiples of 3 with 'Fizz', multiples of 5 with 'Buzz', multiples of both with 'FizzBuzz', and keeping the rest as numbers.

---

## 💡 Intuition

Instead of using separate conditional branches for each combination (such as explicitly checking for divisibility by 15), we can build the string dynamically. If a number is divisible by 3, we append 'Fizz'; if it is also divisible by 5, appending 'Buzz' naturally creates 'FizzBuzz'. If neither condition matches, the string remains empty, signaling that the integer itself should be converted to a string.

---

## 🧠 Algorithmic Pattern

> **Simulation**

---

## 🚀 Approach

1. Initialize an empty list res to store the output string elements.
2. Loop through each integer i from 1 up to n.
3. For each integer i, create a temporary string out initialized to an empty string literal "".
4. Check if i % 3 == 0; if true, append "Fizz" to out.
5. Check if i % 5 == 0; if true, append "Buzz" to out.
6. If out remains empty (out == ""), assign out to the string representation of i using Integer.toString(i).
7. Add out to the res list and return res after the loop completes.

---

## ✅ Why This Works

Appending strings based on divisibility by 3 and 5 inherently handles all four cases: numbers divisible only by 3 get "Fizz", only by 5 get "Buzz", and by both get "FizzBuzz". If a number is divisible by neither 3 nor 5, out remains unchanged from the literal "", allowing the equality check out == "" to succeed and set out to the integer's string representation.

---

## ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — The algorithm processes each integer from 1 to n once with constant-time modular arithmetic and string operations.** |
| Space | **O(n) — An array list of size n is created and populated to store all result strings.** |

### 📊 LeetCode Performance

| Metric | Result |
|---|---|
| Runtime | `3 ms` |
| Memory | `47.2 MB` |

---

## 💻 Solution

[View the complete Java solution →](./solution.java)

---

## 🎯 Key Takeaway

Building strings incrementally based on modular conditions cleanly handles combined divisibility rules without needing duplicate or nested conditional checks.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/fizz-buzz/)
- [My Solution](./solution.java)

---

⭐ Automatically synchronized from an accepted LeetCode submission.
