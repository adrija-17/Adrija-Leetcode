# Column Sum in a Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2-D integer matrix  **mat[][]**. Return a list of integers where  **list[i]** represents the sum of elements of the  **ith** column of the matrix.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [12, 15, 18]
Explanation: Column 1 -> 1+4+7=12, Column 2 -> 2+5+8=15, Column 3 -> 3+6+9=18 
```

```
Input: mat[][] = [[1, 2], [10, 2], [3, 3]]
Output: [14, 7]
Explanation: Column 1 -> 1+10+3=14, Column 2 -> 2+2+3=7 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T18:18:04.060Z  

```java
class Solution {
    public int[] colSum(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] res = new int[cols];

        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += mat[i][j];
            }
            res[j] = sum;
        }
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/column-sum-in-a-matrix/1)