class Solution {
    public long splitArray(int[] nums) {
        int n=nums.length;
        int a[]=new int[n];
        int b[]=new int[n];
        long sum1=0L,sum2=0L;
        for(int i=0;i<n;i++)
        {
            int c=0;
            for(int j=1;j*j<=i;j++)
            {
                if(i%j==0)
                {
                    c++;
                    if(j!=i/j)
                    {
                        c++;
                    }
                }
            }
            if(c==2)
            {
                a[i]=nums[i];
            }
            else
            {
                b[i]=nums[i];
            }
        }
        for(int i=0;i<a.length;i++)
        {
             sum1+=a[i];
        }
        for(int j=0;j<b.length;j++)
        {
             sum2+=b[j];
        }
        return Math.abs(sum1-sum2);
        
    }
}