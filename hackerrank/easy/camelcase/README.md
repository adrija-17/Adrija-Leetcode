# CamelCase

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is a sequence of words in [CamelCase](https://en.wikipedia.org/wiki/CamelCase) as a string of letters, $s$, having the following properties:

* It is a concatenation of one or more *words* consisting of English letters.
* All letters in the first word are *lowercase*. 
* For each of the subsequent words, the first letter is *uppercase* and rest of the letters are *lowercase*.

Given $s$, determine the number of words in $s$.

**Example**  
$s = \textit{oneTwoThree}$  

There are $3$ words in the string: 'one', 'Two', 'Three'.  

**Function Description**

Complete the *camelcase* function in the editor below.  

camelcase has the following parameter(s):

- *string s*: the string to analyze   

**Returns**  

- *int:* the number of words in $s$  

**Input Format**

A single line containing string $s$.

**Constraints**

* $ 1 \le \text{length of s} \le 10^5 $

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-26T06:59:53.490Z  

```java
import java.util.*;
public class CamelCase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        String s=sc.next();
        int c=0;
        for(int i=0; i<s.length(); i++)
        {
            char ch =s.charAt(i);
            if(i==0)
            {
                if(Character.isLowerCase(ch))
                c++;
            }
            else if(Character.isUpperCase(ch))
            c++;
            else
            continue;
        }
        System.out.print(c);
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/camelcase/problem)