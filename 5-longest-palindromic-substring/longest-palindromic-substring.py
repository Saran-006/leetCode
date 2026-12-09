class Solution(object):

    def isP(self,s,l,r):
        a=-1
        b=-1
        print(l,r)
        while(l>=0 and r<len(s) and s[l]==s[r]):
            a=l
            b=r
            l-=1
            r+=1
        # print(s[a:b+1],a,b)
        if a!=-1 and b!=-1:return s[a:b+1]
        else:return ""
        
    def longestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
        i=0
        best=""
        while i<len(s):
            s1=self.isP(s,i,i+1)
            s2=self.isP(s,i,i)
            # print(best,s1,s2)
            if len(best)<len(s1):
                best=s1
            if len(best)<len(s2):
                best=s2
            i+=1
        return best