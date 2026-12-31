# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:** s = "anagram", t = "nagaram"

 **Output:** true

 **Example 2:** 

 **Input:** s = "rat", t = "car"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length, t.length <= 5 * 104`
- `s` and `t` consist of lowercase English letters.

 

 **Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 67.67%)  
**Memory:** 43.9 MB (beats 71.61%)  
**Submitted:** 2026-12-31T18:11:58.406Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
       int l1= s.length();
       int l2= t.length();
       int freq[]=new int[26];
      if(l1!=l2)
      return false;
      else
      {
       for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
      }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)