# Same Odd-Even Digit Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a numeric string  **s**, determine whether the sum of digits at odd positions is equal to the sum of digits at even positions. Positions are counted from 1 starting from the leftmost digit.

 **Examples:** 

```
Input: s = "132"
Output: true
Explanation: The sum of digits at odd places is 1 + 2 = 3. Similarly the sum of digits at even places is 3. 
Since they are equal, the answer is 1.
```

```
Input: s = "123"
Output: false
Explanation: The sum of digits at odd places is 1 + 3 = 4. The sum of digits at even places is 2. 
Since, the sums are not equal, Thus answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T17:58:07.503Z  

```java
class Solution {
    public boolean checkDigitSums(String s) {
        int e = 0, o = 0;
        for (int i = 0; i < s.length(); i++)
        {
            int d = s.charAt(i) - '0';
            if (i % 2 == 0)
            e += d;
            else 
            o += d;
        }
        return e == o;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/difference-between-sums-of-odd-and-even-digits2837/1)