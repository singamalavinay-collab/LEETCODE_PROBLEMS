class Solution {
    public int maximumCount(int[] nums) {
        int l=nums.length;
        int p=0,n=0;
        for(int i=0;i<l;i++)
        {
            if(nums[i]>0)
            {
                p++;
            }
            if(nums[i]<0)
            {
                n++;
            }
        }
        if(n==p)
        {
            return p;
        }
        if(p>n)
        {
            return p;
        }
        return n;
        
    }
}