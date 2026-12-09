class Solution(object):

    def climbStairs(self, n):
        """
        :type n: int
        :rtype: int
        """
        
        l=[1,2]
        i=2
        while i<=n:
            l.append(l[-1]+l[-2])
            i+=1
        
        print(l)

        return l[n-1]
        
        