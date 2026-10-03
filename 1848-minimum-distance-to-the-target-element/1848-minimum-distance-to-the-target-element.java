class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        for( int i=0;i<n;i++)
        {
            if(nums[i]==target)
            {
                int x=Math.abs(i-start);
                if(x<min)
                {
                    min=x;
                }
            }
            
        }
        return min;
    }
}