class Solution {
    public int minMoves(int[] nums) {
        int n=nums.length;
        int c=0;
        Arrays.sort(nums);
        int max=nums[0];
        for(int i=0;i<n;i++)
        {
            if(nums[i]>max)
            {
                max=nums[i];
            }
        }
        for(int i=0;i<n;i++)
        {
            c=c+max-nums[i];
        }
        return c;
        
    }
}