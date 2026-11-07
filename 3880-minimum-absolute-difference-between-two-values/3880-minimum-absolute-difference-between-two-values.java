class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        int ans=-1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(nums[i]==1&&nums[j]==2)
                {
                   int x=Math.abs(i-j);
                    if(x<min)
                    {
                        min=x;
                        ans=min;
                    }
                }
            }
        }
        return ans;
        
    }
}