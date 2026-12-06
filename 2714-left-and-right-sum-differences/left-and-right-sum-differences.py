class Solution(object):
    def leftRightDifference(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        r=sum(nums)
        l=0
        res=[]
        for i in nums:
            r-=i
            res.append(abs(l-r))
            l+=i

        return res
        