class Solution:
    def sumExceptFirstLast(self,arr):
        c=0
        for i in range(len(arr)):
            if i!=0 and i!=len(arr)-1:
                c+=arr[i];
        return c            
     
        