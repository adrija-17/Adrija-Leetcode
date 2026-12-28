# Change the Case based on First Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, the task is to change the complete string to uppercase or lowercase depending on the case of the first character.

 **Examples:** 

```
Input: s = "abCD"
Output: "abcd"
Explanation: The first letter (a) is lowercase. Hence, the complete string is made lowercase.

``` ```
Input: s = "Abcd"
Output: "ABCD"
Explanation: The first letter (A) is uppercase. Hence, the complete string is made uppercase.
```

 **Constraints:** 1<=|s|<=104

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T18:14:13.123Z  

```java
class Solution {
    String modify(String s) {
        if(Character.isLowerCase(s.charAt(0)))
        return s.toLowerCase();
        else
        return s.toUpperCase();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/change-the-string3541/1)