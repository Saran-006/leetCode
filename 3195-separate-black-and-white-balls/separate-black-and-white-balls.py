class Solution(object):
    def minimumSteps(self, s):
        """
        :type s: str
        :rtype: int
        """
        r=0
        o=0
        i=0
        while i<len(s):
            if s[i]=="1":o+=1
            else:r+=o
            i+=1

        return r
            