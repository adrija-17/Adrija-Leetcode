# find-the-odd-occurence4820

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.44 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T18:21:29.943Z  

```java
class Solution {
    int getOddOccurrence(int[] arr) 
    {
    int ans=0;
    for (int i: arr)
    ans=ans^i;
    return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-odd-occurence4820/1)