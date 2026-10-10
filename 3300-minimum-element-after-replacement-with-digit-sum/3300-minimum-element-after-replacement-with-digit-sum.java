class Solution {
    public int minElement(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int x=nums[i];
            int sum=0;
            while(x!=0)
            {
                int y=x%10;
                sum+=y;
                x=x/10;
            }
            ans[i]=sum;
        }
        int min=ans[0];
        for(int i=0;i<n;i++)
        {
            if(ans[i]<min)
            {
                min=ans[i];
            }
        }
        return min;
        
    }
}