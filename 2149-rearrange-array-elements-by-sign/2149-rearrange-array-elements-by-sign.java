class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        int idx1=0;
        int idx2=1;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>0)
            {
                    ans[idx1]=nums[i];
                    idx1+=2;
                
            }
            if(nums[i]<0)
            {
                
                    ans[idx2]=nums[i];
                    idx2+=2;
            
            }
            

            
        }
        return ans;
        
    }
}