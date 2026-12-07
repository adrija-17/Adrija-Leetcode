# Narcissistic Number

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an integer  **n**, determine whether it is a Narcissistic Number. A Narcissistic Number is a number that is equal to the sum of its digits, where each digit is raised to the power of the total number of digits in the number. 

 **Examples:** 

```
Input: n = 407
Output: true
Explanation: 407 has 3 digits. 4³ + 0³ + 7³ = 64 + 0 + 343 = 407 Hence, 407 is a Narcissistic Number.
```

```
Input: n = 111
Output: false
Explanation: 111 has 3 digits. 1³ + 1³ + 1³ = 1 + 1 + 1 = 3 Since 3 is not equal to 111, it is not a Narcissistic Number.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T17:42:54.409Z  

```java
class Solution {
    public boolean isNarcissistic(int n) {
        int t=n;
        int s=0;
        int p = String.valueOf(n).length();
        while(t>0)
        {
            int d = t % 10;
             s = s + (int) Math.pow(d, p);
              t = t / 10;
        }
        if(s==n)
        return true;
        else
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/narcissistic-number4852/1)