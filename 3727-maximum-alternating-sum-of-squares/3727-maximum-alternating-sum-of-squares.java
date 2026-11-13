class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long sum=0;
        for(int i=0;i<n;i++)
        {
            long x=nums[i];
            if(i<n/2)
            {
                sum-=x*x;
            }
            else
            {
                sum+=x*x;
            }
        }
        return sum;
        
    }
}