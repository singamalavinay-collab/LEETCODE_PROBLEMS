class Solution {
    public int alternatingSum(int[] nums) {
        int n=nums.length;
        int evensum=0,oddsum=0;
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                evensum+=nums[i];
            }
            if(i%2!=0)
            {
                oddsum+=nums[i];
            }
        }
        return evensum-oddsum;
        
    }
}