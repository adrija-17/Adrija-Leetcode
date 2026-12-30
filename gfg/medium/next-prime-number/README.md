# Next Prime Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n**, find the smallest prime number strictly greater than **n**.

 **Examples:** 

```
Input: n = 15
Output: 17
Explanation: 17 is next prime number.
``` ```
Input: n = 7
Output: 11
Explanation: 11 is the smallest prime number strictly greater than 7.
```

## Solution

**Language:** Java  
**Runtime:** 0.17 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T18:14:08.409Z  

```java
class Solution {
    public static int nextPrime(int n) {
        int x = n + 1;
        while (!isPrime(x)) {
            x++;
        }
        return x;
    }

    private static boolean isPrime(int x) {
        if (x < 2) 
        return false;
        if (x < 4)
        return true;         
        if (x % 2 == 0)
        return false;
        for (int i = 3; (long) i * i <= x; i += 2) {
            if (x % i == 0) 
            return false;
        }
        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/next-prime-number/1)