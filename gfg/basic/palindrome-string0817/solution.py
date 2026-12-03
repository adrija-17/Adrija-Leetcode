class Solution:
    def isPalindrome(self, s):
        rev = ""
        for i in range(len(s) - 1, -1, -1):
            rev = rev + s[i]

        if rev == s:
            return True
        else:
            return False