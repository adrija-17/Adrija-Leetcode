# Sort the People

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of strings `names`, and an array `heights` that consists of  **distinct**  positive integers. Both arrays are of length `n`.

For each index `i`, `names[i]` and `heights[i]` denote the name and height of the `ith` person.

Return `names` *sorted in  **descending**  order by the people's heights*.

 

Original
Java
 **Example 1:** 

```
Input: names = ["Mary","John","Emma"], heights = [180,165,170]
Output: ["Mary","Emma","John"]
Explanation: Mary is the tallest, followed by Emma and John.

```

 **Example 2:** 

```
Input: names = ["Alice","Bob","Bob"], heights = [155,185,150]
Output: ["Bob","Alice","Bob"]
Explanation: The first Bob is the tallest, followed by Alice and the second Bob.

```

 

 **Constraints:** 

- n == names.length == heights.length
- 1 <= n <= 103
- 1 <= names[i].length <= 20
- 1 <= heights[i] <= 105
- names[i] consists of lower and upper case English letters.
- All the values of heights are distinct.

## Solution

**Language:** Java  
**Runtime:** 22 ms (beats 20.70%)  
**Memory:** 46.4 MB (beats 93.55%)  
**Submitted:** 2026-12-11T18:24:50.817Z  

```java
class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = heights.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (heights[i] < heights[j]) {

                    int temp = heights[i];
                    heights[i] = heights[j];
                    heights[j] = temp;

                    String t = names[i];
                    names[i] = names[j];
                    names[j] = t;
                }
            }
        }

        return names;
    }
}
    
```

---

[View on LeetCode](https://leetcode.com/problems/sort-the-people/)