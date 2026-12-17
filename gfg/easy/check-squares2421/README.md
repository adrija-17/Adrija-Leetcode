# Check Sum of Two Squares

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, determine whether there exist two whole numbers a and b such that: **a2 + b2 = n**.

 **Examples :** 

```
Input: n = 1
Output: true
Explanation: 12 + 02 = 1. So, the output is true.
``` ```
Input: n = 2
Output: true
Explanation: 12 + 12 = 2. So, the output is true.
``` ```
Input: n = 7
Output: false 
Explanation: We don't have a or b, which when summed after squaring gives 7. So, Output is false.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T17:09:06.659Z  

```java
class Solution {
    public boolean checkSquares(int n)
    {
        for (int a = 0; (long) a * a <= n; a++) 
        {
            int rest = n - a * a;
            int b = (int) Math.sqrt(rest);
            if (b * b == rest) 
            return true;
        }
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-squares2421/1)