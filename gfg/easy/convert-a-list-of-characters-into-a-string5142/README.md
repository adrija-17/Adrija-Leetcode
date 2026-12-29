# Concatenate List of Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of lower case English characters as strings, merge all of them into a string. Note that the size of every string in the input array is 1 only.

 **Examples:** 

```
Input: arr[] = ["g", "e", "e", "k", "s", "f", "o", "r", "g", "e", "e", "k", "s"]
Output: geeksforgeeks
Explanation: combined all the characters to form a single string.

``` ```
Input: arr[] = ["e", "e", "b", "a"]
Output: eeba
Explanation: combined all the characters to form a single string. 
```

## Solution

**Language:** Java  
**Runtime:** 0.24 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T18:29:32.029Z  

```java
class Solution {
    public String charToStr(String[] arr) {
        // code here
        return String.join("", arr);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-a-list-of-characters-into-a-string5142/1)