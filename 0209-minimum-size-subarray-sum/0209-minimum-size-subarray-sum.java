class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int l=Integer.MAX_VALUE;
        int i=0,sum=0;
        for(int j=0;j<n;j++)
        {
            sum+=nums[j];
            while(sum>=target)
            {
                l=Math.min(l,j-i+1);
                sum=sum-nums[i];
                i++;
            }
        }

        if(l==Integer.MAX_VALUE)
        {
            return 0;
        }
        return l;

        
    }
}