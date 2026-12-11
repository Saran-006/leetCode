class Solution(object):
    def minimumSteps(self, s):
        """
        :type s: str
        :rtype: int
        """
        r=0
        o=0

        for i in s:
            if i=="1":
                o+=1
            else:
                r+=o

        return r
            