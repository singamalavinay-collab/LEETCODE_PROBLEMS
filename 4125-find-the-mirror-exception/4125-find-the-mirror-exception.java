class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int sum=0;
            int x=nums[i];
            while(x!=0)
            {
                int d=x%10;
                sum=sum*10+d;
                x=x/10;
            }
            ans[i]=sum;
        }
        for(int i=0;i<n;i++)
        {
            boolean found= false;
            int y=ans[i];
            for(int j=0;j<n;j++)
            {
                if(y==nums[j])
                {
                    found=true;
                    break;
                }
                    
                    
            }
            if(found==false)
            {
                return nums[i];
            }
            
        }
        return -1;





        
    }
}