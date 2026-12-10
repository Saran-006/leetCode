class Solution(object):
    def plusOne(self, nums):
        """
        :type digits: List[int]
        :rtype: List[int]
        """
        i=len(nums)-1
        rem=0
        nums[-1]+=1
        while i>=0:
            nums[i]+=rem
            rem=0
            if nums[i]>9:
                rem+=1
                nums[i]-=10
            i-=1
        res=[]
        if rem!=0:
            res.append(rem)
        res.extend(nums)
        return res