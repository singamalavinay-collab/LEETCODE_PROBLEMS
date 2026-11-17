class Solution {
    public int countConsistent(int[] nums) {
        int n=nums.length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            int x=nums[i];
            int y=nums[i];
            for(int j=i;j<n;j++)
            {
                x=x & nums[j];
                y=Math.min(y,nums[j]);
                if(x==y)
                {
                    c++;
                }
            }
        }
        return c;

        
    }
}