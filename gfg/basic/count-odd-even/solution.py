class Solution:
	def countOddEven(self, arr):
		#Code here
		e=0
		o=0
		for i in arr:
		    if i%2!=0:
		        o=o+1
            else:
                e=e+1
        return [o,e]        
		        