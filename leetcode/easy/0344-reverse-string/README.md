# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

 

Original
Java
 **Example 1:** 

```
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]

```

 **Example 2:** 

```
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is a printable ascii character.

## Solution

**Language:** Java  
**Runtime:** 153 ms (beats 4.02%)  
**Memory:** 49.3 MB (beats 5.64%)  
**Submitted:** 2026-12-28T18:29:30.692Z  

```java
class Solution {
    public void reverseString(char[] s) {
        int front =0, back=s.length-1;
       while(front<back)
        {
            char temp=s[front];
            s[front]=s[back];
            s[back]=temp;
            back--;
            front++;
        }
        for(int i=0; i<s.length;i++)
        System.out.print(s[i]);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-string/)