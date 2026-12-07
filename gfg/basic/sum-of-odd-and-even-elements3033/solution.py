class Solution:
    def findSum(self, n):
        k = n // 2                  
        m = (n + 1) // 2
        return [m * m, k * (k + 1)]