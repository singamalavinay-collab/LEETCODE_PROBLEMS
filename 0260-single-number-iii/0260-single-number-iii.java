class Solution {
    public int[] singleNumber(int[] nums) {
        int n=nums.length;
        int ans[]=new int[2];
        Arrays.sort(nums);
        int idx=0;
        if(n<=2)
        {
            return nums;
        }
        for(int i=0;i<n;i++)
        {
            if((i==0||nums[i]!=nums[i-1])&&(i==n-1||nums[i]!=nums[i+1]))
            {
                ans[idx]=nums[i];
                idx=1;
                
            }
            

        }
        return ans;
        
    }
}