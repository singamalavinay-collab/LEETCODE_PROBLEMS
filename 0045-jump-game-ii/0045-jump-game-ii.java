class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        int c=0;
        int max=0;
        int end=0;
        for(int i=0;i<n-1;i++)
        {
            
            if(i+nums[i]>max)
            {
                max=i+nums[i];
            
            }
            if(i==end)
            {
                c++;
                end=max;
            }
        }
        return c;
        
    }
}