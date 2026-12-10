# The Temperature Tracker 1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A weather monitoring station records the temperature of a city for n consecutive days.

For every pair of consecutive days:

- If the temperature increases, count it as a rise.
- If the temperature decreases, count it as a fall.
- If the temperature remains unchanged, count neither.

Determine whether the number of rises is greater than, less than or equal to the number of falls.

 **Input Format** 

The first line contains an integer t, denoting the number of test cases.

For each test case:

The first line contains an integer n, denoting the number of days.

The second line contains n space-separated integers representing the temperatures recorded on those days.

 **Constraints** 

- 1 <= t <= 1000
- 1 <= n <= 1000
- -100 <= a[i] <= 100

The sum of n over all test cases does not exceed 10^5.

 **Output Format** 

For each test case:

Print WARMER if the number of rises is greater than the number of falls.

Print COOLER if the number of falls is greater than the number of rises.

Print SAME if both counts are equal.

Print each answer on a new line.

 **Sample Input 0** 

```
1
6
20 25 23 23 28 30

```

 **Sample Output 0** 

```
WARMER

```

 **Explanation 0** 

- 20 to 25: Rise
- 25 to 23: Fall
- 23 to 23: Unchanged
- 23 to 28: Rise
- 28 to 30: Rise

There are 3 rises and 1 fall.

Hence, the output is WARMER.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T10:28:13.678Z  

```java
import java.util.*;
public class Weather
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner (System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
        int n= sc.nextInt();
        int arr[]=new int[n];
        int rise=0,fall=0,i;
         for(i=0;i<n; i++ )
            {
              arr[i]=sc.nextInt();
            }  
            for(i=0;i<n-1; i++ )
            {
            if(arr[i]<arr[i+1])
            rise++;
            else if(arr[i]==arr[i+1])
            continue;
            else
            fall++;
        }
        if(rise>fall)
        System.out.println("WARMER");
        else if(fall>rise)
        System.out.println("COOLER");
        else
        System.out.println("SAME");
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/the-temperature-tracker-1/problem)