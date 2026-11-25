class Solution(object):
    def dominantIndices(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n=len(nums)
        t=0
        c=0
        avg=0
        for i in range(n-1):
            t=sum(nums[i+1:])
            avg=t/(n-i-1)

            if(nums[i]>avg):
                c+=1
        return c