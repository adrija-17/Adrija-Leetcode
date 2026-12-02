# Divisibility by 4 Check

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a number in form of a string  **s**. Check whether it is  **divisible by 4**  or not.

 **Examples :** 

```
Input: s = "1124"
Output: true
Explanation: The last two digits of "1124" are 24. Since 24 is divisible by 4, the given number is also divisible by 4. Hence, the output is true.

```

```
Input: s = "7"
Output: false
Explanation: As 7 % 4 = 3, the number is not divisible by 4. Hence, the output is false.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T19:40:54.456Z  

```java
class Solution {
    boolean divisibleBy4(String s) {
        int n = s.length();
        String last = n >= 2 ? s.substring(n - 2) : s;
        return Integer.parseInt(last) % 4 == 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-divisible-by-43813/1)