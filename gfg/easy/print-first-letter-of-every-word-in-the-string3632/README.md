# First Letter of Every Word

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, create a string with the first letter of every word in the string. The string **s** contains lower case English alphabets and its words have a single space between them. 

 **Examples:** 

```
Input: s = "geeks for geeks"
Output: "gfg"
Explanation: 
First word starts at index 0, take 'g' 
After first space, next word starts with 'f'
After second space, next word starts with 'g'
``` ```
Input: s = "bad is good"
Output: "big"
```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-15T17:52:30.938Z  

```java
class Solution {
    String firstAlphabet(String s) {
        // code here
        String st="";
        s=" "+s;
       for (int i = 0; i < s.length() - 1; i++)
       {
        if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') 
        {
          st += s.charAt(i + 1);
         }
        }
      return st;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-first-letter-of-every-word-in-the-string3632/1)