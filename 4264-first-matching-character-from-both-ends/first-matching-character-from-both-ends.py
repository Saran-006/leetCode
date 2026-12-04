class Solution(object):
    def firstMatchingIndex(self, s):
        """
        :type s: str
        :rtype: int
        """
        i=0
        while i<=len(s)/2:
            if s[i]==s[len(s)-1-i]:
                return i
            i+=1
        return -1
        