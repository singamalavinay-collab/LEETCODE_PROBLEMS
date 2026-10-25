class Solution {
    public int peakValleyDifference(int[] nums) {
        int n=nums.length;
        int pc=0,vc=0;
        for(int i=1;i<n-1;i++)
        {
            if(nums[i]>nums[i-1]&&nums[i]>nums[i+1])
            {
                pc+=nums[i];
            }
            if(nums[i]<nums[i-1]&&nums[i]<nums[i+1])
            {
                vc+=nums[i];;
            }
        }
        return pc-vc;
        
    }
}