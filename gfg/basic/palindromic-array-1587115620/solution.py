class Solution:
    def isPalinArray(self, arr):
        for i in arr:
            t=i
            rev=0
            while t>0:
                d=t%10
                rev=rev*10+d
                t=t//10
            if rev!=i:
                return False
        return True
        
            