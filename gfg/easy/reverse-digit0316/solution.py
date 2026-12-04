class Solution:
	def reverseDigits(self, n):
		# Code here
		s=str(n)
        rev=""
        for i in range (len(s)-1,-1,-1):
		    rev+=s[i]
        return int(rev)
    