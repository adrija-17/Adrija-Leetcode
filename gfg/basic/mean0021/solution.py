class Solution:
    def findMean(self, arr):
        # code here 
        c=0
        s=0
        for i in arr:
            c=c+1
            s=s+i
        return s//c    