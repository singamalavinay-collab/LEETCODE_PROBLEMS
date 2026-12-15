class Solution {
    public boolean hasTrailingZeros(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            boolean found=false;
            for(int j=i+1;j<n;j++)
            {
                int v=nums[i]|nums[j];
                if((v&1)==0)
                {
                    found=true;
                    break;
                }
            }
            if(found==true)
            {
                return true;
            }
        }
        return false;
        
    }
}