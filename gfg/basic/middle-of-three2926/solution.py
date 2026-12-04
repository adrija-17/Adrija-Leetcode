class Solution:
    def middle(self, a, b, c):
        #code here
       maxi= max(a,max(b,c))
       mini = min(b,min(a,c))
       return  a + b + c - maxi - mini