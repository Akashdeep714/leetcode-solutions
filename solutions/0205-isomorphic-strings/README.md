# 🧩 205. Isomorphic Strings

> **Difficulty:** 🟢 Easy  
> **Topics:** Hash Table · String  
> **Solutions:** 2 unique approach(es)  
> **Language:** Java

[🔗 View Problem on LeetCode](https://leetcode.com/problems/isomorphic-strings/)

---

## 📝 Problem

Determine if two strings s and t are isomorphic, meaning characters in s can be replaced one-to-one to form t while preserving character order and mapping uniqueness.

---

## 🛠️ Solutions

This folder contains **2 unique accepted implementation(s)** for the same problem. Repeated submissions of identical code are ignored automatically.

### 🧠 Solution 1 — Two Hash Maps / Bijective Mapping

> **Language:** Java
> **Runtime:** `18 ms`  
> **Memory:** `43.2 MB`

#### 💡 Intuition

For two strings to be isomorphic, every character in s must map to exactly one character in t, and no two distinct characters in s can map to the same character in t (a true 1-to-1 or bijective mapping). A single hash map from s to t is insufficient because it only prevents a single character in s from mapping to multiple characters in t, but allows multiple characters in s to map to the same target character in t. To handle both directions of the bijection, the algorithm maintains two separate hash maps: sToT and tToS. When iterating through character pairs, if a new mapping is found, both maps are updated. If a conflict is detected in either map, the strings cannot be isomorphic.

#### 🧠 Algorithmic Pattern

> **Two Hash Maps / Bijective Mapping**

#### 🚀 Approach

1. Initialize two hash maps: sToT to map characters from s to t, and tToS to map characters from t to s.
2. Iterate through both strings index by index from 0 to s.length() - 1, retrieving character _s from s and _t from t at index i.
3. If neither _s is present in sToT nor _t is present in tToS, create a new bidirectional mapping by putting (_s, _t) into sToT and (_t, _s) into tToS.
4. If _s is not present in sToT (meaning _t is already mapped to a different character in s), return false.
5. If _t is not present in tToS (meaning _s is already mapped to a different character in t), return false.
6. If both characters are already present in their respective maps but sToT.get(_s) != _t and tToS.get(_t) != _s, return false due to a mapping inconsistency.
7. If the loop finishes processing all character pairs without detecting any mapping conflict, return true.

#### ✅ Why This Works

A valid isomorphism requires a bijective function between the character sets of string s and string t. By maintaining sToT and tToS simultaneously, the algorithm guarantees both injectivity and surjectivity: sToT ensures that each character in s maps to at most one character in t, while tToS ensures that no two characters in s share the same target character in t. Any break in this reciprocal relationship triggers an immediate false return.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — The algorithm processes the strings of length n in a single linear scan, performing constant O(1) average time map lookups and insertions at each character position.** |
| Space | **O(1) — The maximum number of entries in the two hash maps is upper-bounded by the fixed size of the valid ASCII character set (at most 256 unique keys), resulting in constant O(1) auxiliary space.** |

#### 💻 Solution

[View the complete Java solution →](./solution.java)

#### 🎯 Key Takeaway

Verifying a one-to-one (bijective) mapping between two domains requires checking constraints in both directions, which can be elegantly handled using two complementary hash maps.

---

### 🧠 Solution 2 — String Transformation / Canonical Representation

> **Language:** Java
> **Runtime:** `24 ms`  
> **Memory:** `47.1 MB`

#### 💡 Intuition

Two strings are isomorphic if and only if their characters repeat in the exact same position relative to their first appearance. By replacing each character with the index where it was first seen, we construct a normalized signature string. Two isomorphic strings will produce identical signatures.

#### 🧠 Algorithmic Pattern

> **String Transformation / Canonical Representation**

#### 🚀 Approach

1. Create a helper function that maps each character in a string to its first occurrence index using a hash map.
2. Iterate through the string, building a space-separated sequence of first-seen indices using a StringBuilder.
3. Generate canonical index signature strings for both string s and string t.
4. Compare the two generated signature strings for equality using standard string comparison.

#### ✅ Why This Works

Replacing characters with their first occurrence index abstracts away character identities while perfectly preserving positional structure and repetition patterns.

#### ⏱️ Complexity

| Metric | Complexity |
|---|---|
| Time | **O(n) — Building each signature takes O(n) time, and comparing the two resulting strings of length O(n) takes O(n) time.** |
| Space | **O(n) — Constructing the explicit canonical signature strings requires memory proportional to the string length n.** |

#### 💻 Solution

[View the complete Java solution →](./solution-2.java)

#### 🎯 Key Takeaway

Normalizing data into a canonical signature is a powerful technique for structural equality comparisons without direct pairwise mapping.


---

## 🎯 Key Takeaway

This repository currently contains 2 unique approaches for this problem. Comparing them makes the trade-off between their time, space, and implementation ideas easier to see.

---

## 🔗 Useful Links

- [LeetCode Problem](https://leetcode.com/problems/isomorphic-strings/)
- [Solutions in this folder](.)

---

⭐ Automatically synchronized from accepted LeetCode submissions.
