# 🧩 412. Fizz Buzz

> **Difficulty:** 🟢 Easy  
> **Topics:** Math · String · Simulation  
> **Solutions:** 2 unique approach(es)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/fizz-buzz/)

---

## 📝 Problem

Generate a 1-indexed list of strings for numbers from 1 to n, replacing multiples of 3 with 'Fizz', multiples of 5 with 'Buzz', multiples of both with 'FizzBuzz', and keeping the rest as numbers.

---

## 🛠️ Solutions

This folder contains **2 unique accepted implementation(s)** for the same problem. Repeated submissions of identical code are ignored automatically.

### 🧠 Solution 1 — Simulation

> **Language:** Java
> **Runtime:** `3 ms`  
> **Memory:** `47.2 MB`

#### 💡 Intuition

Instead of using separate conditional branches for each combination (such as explicitly checking for divisibility by 15), we can build the string dynamically. If a number is divisible by 3, we append 'Fizz'; if it is also divisible by 5, appending 'Buzz' naturally creates 'FizzBuzz'. If neither condition matches, the string remains empty, signaling that the integer itself should be converted to a string.

#### 🧠 Algorithmic Pattern

> **Simulation**

#### 🚀 Approach

1. Initialize an empty list res to store the output string elements.
2. Loop through each integer i from 1 up to n.
3. For each integer i, create a temporary string out initialized to an empty string literal "".
4. Check if i % 3 == 0; if true, append "Fizz" to out.
5. Check if i % 5 == 0; if true, append "Buzz" to out.
6. If out remains empty (out == ""), assign out to the string representation of i using Integer.toString(i).
7. Add out to the res list and return res after the loop completes.

#### ✅ Why This Works

Appending strings based on divisibility by 3 and 5 inherently handles all four cases: numbers divisible only by 3 get "Fizz", only by 5 get "Buzz", and by both get "FizzBuzz". If a number is divisible by neither 3 nor 5, out remains unchanged from the literal "", allowing the equality check out == "" to succeed and set out to the integer's string representation.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — The algorithm processes each integer from 1 to n once with constant-time modular arithmetic and string operations.** |
| Space | **O(n) — An array list of size n is created and populated to store all result strings.** |

#### 💻 Solution

[View the complete Java solution →](./solution.java)

#### 🎯 Key Takeaway

Building strings incrementally based on modular conditions cleanly handles combined divisibility rules without needing duplicate or nested conditional checks.

---

### 🧠 Solution 2 — Hash Table / Data-Driven Simulation

> **Language:** Java
> **Runtime:** `5 ms`  
> **Memory:** `46.7 MB`

#### 💡 Intuition

If the problem requirement expands to include more mappings (e.g., 7 -> 'Jazz'), hardcoding `if` conditions becomes messy and error-prone. Mapping divisors to their corresponding word in a hash table decouples the mapping rules from the iteration logic.

#### 🧠 Algorithmic Pattern

> **Hash Table / Data-Driven Simulation**

#### 🚀 Approach

1. Populate a Hash Map with mappings from integer divisors to string replacements (e.g., 3 -> 'Fizz', 5 -> 'Buzz').
2. Maintain an ordered list of divisors to dictate the string concatenation order.
3. Iterate from 1 to n.
4. For each number, iterate through the list of divisors. If divisible, retrieve the corresponding string from the map and append it.
5. If the result string remains empty, convert the number to a string.
6. Append the final string to the result list.

#### ✅ Why This Works

Iterating over the mapping dictionary dynamicizes the divisibility checks, ensuring any number of arbitrary rules can be evaluated in sequence without altering the core loop logic.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — For each of the n iterations, we perform a fixed number of operations equal to the number of rules stored in the map (which is a constant, 2). Thus, overall time complexity is O(n).** |
| Space | **O(1) — The auxiliary space used by the HashMap and key list is fixed and independent of n, requiring O(1) auxiliary space beyond the output list.** |

#### 💻 Solution

[View the complete Java solution →](./solution-2.java)

#### 🎯 Key Takeaway

Decoupling logic from data via Hash Maps allows rules to be added or modified dynamically without changing the control flow structure.


---

## 🎯 Key Takeaway

This repository currently contains 2 unique approaches for this problem. Comparing them makes the trade-off between their time, space, and implementation ideas easier to see.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/fizz-buzz/)
- [Solutions in this folder](.)

---

⭐ Automatically synchronized from accepted LeetCode submissions.
