class Solution:
    def isPrime(self, n):
        if n==1:
            return False
        elif n==2:
            return True
        else:
            c=0
            for i in range(2,int(n**0.5)+1):
                if n%i==0:
                    c+=1
                
        if c==0:
            return True
        else:
            return False