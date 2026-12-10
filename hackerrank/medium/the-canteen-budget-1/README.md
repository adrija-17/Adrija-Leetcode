# The Canteen Budget 1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

During the lunch break, a student visits the college canteen to purchase n food items.

Each food item costs p rupees, and the student has a total budget of b rupees.

Determine whether the student has enough money to purchase all n items.

The student can purchase all the items if their total cost is less than or equal to the available budget.

 **Input Format** 

The first line contains an integer t, denoting the number of test cases.

Each of the next t lines contains three space-separated integers n, p and b, representing the number of items, the price of each item and the available budget, respectively.

 **Constraints** 

- 1 <= t <= 1000
- 1 <= n <= 10^4
- 1 <= p <= 10^4
- 0 <= b <= 10^9

 **Output Format** 

For each test case, print YES if the student can purchase all the items. Otherwise, print NO.

Print each answer on a new line.

 **Sample Input 0** 

```
1
5 20 120

```

 **Sample Output 0** 

```
YES

```

 **Explanation 0** 

The student wants to purchase 5 items, each costing 20 rupees.

Total cost = 5 * 20 = 100 rupees.

Since 100 is less than or equal to the available budget of 120 rupees, the output is YES.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T10:04:20.209Z  

```java
import java.util.*;
public class Canteen
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int t= sc.nextInt();
        while(t-->0)
        {
        int n= sc.nextInt();
        int p = sc.nextInt();
        int b = sc.nextInt();
        if(n*p<=b)
        System.out.println("YES");
        else
        System.out.println("NO");
        }
}
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/the-canteen-budget-1/problem)