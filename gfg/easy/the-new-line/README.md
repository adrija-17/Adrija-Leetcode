# Print with New Line

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is a string  " **Geeks for Geeks"**, print each word on a separate line.

 **Note:** No input required for this problem.

 **Example :** 

```
Input: Not Required
Output: Geeks
        for
        Geeks
Explanation: Each word is printed on a separate line.
```

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T18:24:01.670Z  

```java
class GFG {
    public static void main(String[] args) {
        String st="";
        String s="Geeks for Geeks ";
        for(int i=0; i<s.length();i++)
        {
            char c= s.charAt(i);
            if(c==' ')
            {
            System.out.println(st);
            st="";
            }
            else
            st+=c;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/the-new-line/1)