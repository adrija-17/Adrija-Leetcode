# Alternate Merge Two Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings **s1** and **s2**, merge them alternatively i.e. the first character of s1 then the first character of s2 and so on till the strings end. **Note:**  Add the whole string if other string is empty.

 **Examples:** 

```
Input: s1 = "Hello", s2 = "Bye"
Output: "HBeylelo"
Explanation: The characters of both the given strings are arranged alternatively.

``` ```
Input: s1 = "abc", s2 = "def"
Output: "adbecf"
Explanation: The characters of both the given strings are arranged alternatively.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-23T18:37:58.217Z  

```java
class Solution {
    String merge(String s1, String s2) {
     int l= s1.length()+s2.length();
     char c1,c2;
     String s="";
    for (int i=0; i<l;i++)
     {
         if(i<s1.length())
         {
           c1= s1.charAt(i);
           s=s+c1;
         }
          if(i<s2.length())
          {
            c2= s2.charAt(i);
            s=s+c2;
          }
    }
    return s;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/merge-two-strings2736/1)