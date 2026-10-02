class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        long pro=1;
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==0)
            {
                c++;
            }
            else
            {
                pro*=nums[i];
            }
        }
        if(c>1)
        {
            return ans;
        }
        if(c==1)
        {
            for(int i=0;i<n;i++)
            {
                if(nums[i]==0)
                {
                    ans[i]=(int)pro;
                }
            }
        }
        else
        {
            for(int i=0;i<n;i++)
            {
                ans[i]=(int)(pro/nums[i]);
            }
        }
        return ans;
        
    }
}