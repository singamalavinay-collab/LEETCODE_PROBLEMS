class Solution {
    public int sumOddLengthSubarrays(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                if((j-i+1)%2!=0)
                {
                    for(int k=i;k<=j;k++)
                    {
                        sum+=nums[k];
                    }
                }
            }
        }
        return sum;
        
    }
}