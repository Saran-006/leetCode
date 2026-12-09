class Solution(object):
    def mySqrt(self, x):
        i=0
        while(i*i<=x):
            i+=1
        
        high=x-(i*i)
        i-=1
        low=x-(i*i)
        if high>low:return i-1
        else:return i
        