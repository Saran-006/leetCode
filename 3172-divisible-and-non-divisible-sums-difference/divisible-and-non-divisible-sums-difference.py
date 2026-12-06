class Solution(object):
    def differenceOfSums(self, n, m):
        """
        :type n: int
        :type m: int
        :rtype: int
        """
        i=1
        n1=0
        n2=0
        while i<=n:
            if i%m==0:n2+=i
            else:n1+=i
            i+=1
        return n1-n2
        