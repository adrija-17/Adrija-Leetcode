# Automorphic Number

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a number  **n**, check whether the number is an Automorphic or not. A number is called an Automorphic if and only if the square of the number ends with the number itself.

 **Examples:** 

```
Input: n = 76
Output: true
Explanation: 762 = 5776
The square ends with 76, which is the original number. Hence, it is an Automorphic number.
```

```
Input: n = 14
Output: false
Explanation: 142 = 196
The square does not end with 14. Hence, it is not an Automorphic number.
```

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T17:55:18.252Z  

```py
class Solution:
    def isAutomorphic(self, n: int) -> str:
        c = len(str(n)) 
        
        if n * n % 10 ** c == n:
            return "true"
        else:
            return "false"
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/automorphic-number4721/1)