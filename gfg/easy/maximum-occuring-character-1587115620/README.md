# Most Frequent Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** of lowercase English letters, find the character that occurs the most. If more than one character has the maximum frequency, return the lexicographically smallest one.

 **Examples:** 

```
Input: s = "testsample"
Output: 'e'
Explanation: 'e' is the character which is having the highest frequency.
``` ```
Input: s = "output"
Output: 't'
Explanation: 't' and 'u' are the characters with the same frequency, but 't' is lexicographically smaller.
```

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T18:18:32.184Z  

```java
class Solution {
    public char maxOccurringChar(String s) {
      
          char best='a';
          int max=0;
          for(char ch='a';ch<='z';ch++)
          {
              int c=0;
              for(int i=0; i<s.length();i++)
              {
                  if(s.charAt(i)==ch)
                  c++;
              }
              if(c>max)
              {
                  max=c;
                  best=ch;
              }
          }
          return best;
      }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-occuring-character-1587115620/1)