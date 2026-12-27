# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a **palindrome**, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

```

 **Example 2:** 

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.

```

 **Example 3:** 

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.

```

 

 **Constraints:** 

- `1 <= s.length <= 2 * 105`
- `s` consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 247 ms (beats 5.23%)  
**Memory:** 47.6 MB (beats 5.61%)  
**Submitted:** 2026-12-27T18:31:41.083Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        String st="";
        for(int i=0; i<s.length(); i++)
        {
         if(Character.isLetterOrDigit(s.charAt(i)))
         st=st+s.charAt(i);
        }
        String rev = "";
          for (int i = st.length() - 1; i >= 0; i--)
           {
           rev = rev + st.charAt(i);
           }
           return rev.equals(st);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)