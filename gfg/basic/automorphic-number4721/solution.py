class Solution:
    def isAutomorphic(self, n: int) -> str:
        c = len(str(n)) 
        
        if n * n % 10 ** c == n:
            return "true"
        else:
            return "false"