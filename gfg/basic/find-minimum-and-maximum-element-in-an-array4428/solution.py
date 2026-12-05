class Solution:
    def getMinMax(self, arr):
        # code here
        maxi=arr[0]
        mini=arr[0]
        for i in arr:
            if i<mini:
                mini = i
            elif i>maxi:
                maxi=i
            else:
                continue
        return (mini,maxi)      