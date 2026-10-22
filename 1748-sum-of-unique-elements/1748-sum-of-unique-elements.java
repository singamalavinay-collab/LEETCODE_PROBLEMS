class Solution {
    public int sumOfUnique(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int c=1,sum1=0,sum2=0,x=0;
        for(int i=0;i<n;i++)
        {
            sum1+=nums[i];

        }
        for(int j=0;j<n;j++)
        {
            if(j>0&&nums[j]==nums[j-1]||j<n-1&&nums[j]==nums[j+1])
            {
                sum2+=nums[j];
            }
        }
        return sum1-sum2;
        
    }
}