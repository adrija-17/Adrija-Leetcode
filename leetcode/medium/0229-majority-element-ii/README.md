# Majority Element II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: [3]

```

 **Example 2:** 

```
Input: nums = [1]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1,2]
Output: [1,2]

```

 

 **Constraints:** 

- `1 <= nums.length <= 5 * 104`
- `-109 <= nums[i] <= 109`

 

 **Follow up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 76.12%)  
**Memory:** 52.1 MB (beats 51.55%)  
**Submitted:** 2027-01-01T17:19:20.287Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1 = 0, c2 = 0;
        int el1 = Integer.MIN_VALUE, el2 = Integer.MIN_VALUE;

        
        for (int i = 0; i < nums.length; i++) {
            if (c1 == 0 && nums[i] != el2) {
                c1 = 1;
                el1 = nums[i];
            } else if (c2 == 0 && nums[i] != el1) {
                c2 = 1;
                el2 = nums[i];
            } else if (nums[i] == el1) {
                c1++;
            } else if (nums[i] == el2) {
                c2++;
            } else {
                c1--;
                c2--;
            }
        }

        List<Integer> ans = new ArrayList<>();
        c1 = 0;
        c2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == el1) c1++;
            if (nums[i] == el2) c2++;
        }

        int threshold = nums.length / 3;
        if (c1 > threshold) ans.add(el1);
        if (c2 > threshold && el1 != el2) ans.add(el2);

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)