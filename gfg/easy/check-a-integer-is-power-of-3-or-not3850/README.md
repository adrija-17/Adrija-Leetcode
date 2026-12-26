# Check Power of 3

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer **n**, find if it is a power of **3**. A number is said to be a power of **3** if it can be expressed as  for some non-negative integer **x**.

 **Examples:** 

```
Input: n = 3
Output: true
Explanation: 3 = 31, so it is a power of 3.
``` ```
Input: n = 1
Output: true
Explanation: 1 = 30, so it is a power of 3.
```

 **Constraints:** 1 ≤ n ≤ 109

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T18:18:51.904Z  

```java
class Solution {
    static boolean isPowerOf3(int n) {
        int c=0;
        for(int i=0; i<=20; i++)
        {
            if(n==(long)Math.pow(3,i))
            {
                c=1;
                break;
            }
        }
        if(c==1)
        return true;
        else
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-a-integer-is-power-of-3-or-not3850/1)