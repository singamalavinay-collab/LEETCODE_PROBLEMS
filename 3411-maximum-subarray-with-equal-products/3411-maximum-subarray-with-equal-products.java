class Solution {
      public long gcd(long a, long b)
        {
            while(b!=0)
            {
                long temp=b;
                b=a%b;
                a=temp;


            }
            return a;
        }
    public int maxLength(int[] nums) {
        int n=nums.length;
       int d=0;
        for(int i=0;i<n;i++)
        {
            long p=1,l=1,g=0;
            for(int j=i;j<n;j++)
            {
                long x=nums[j];
                p*=x;
                g=gcd(g,x);
                l=(l*x)/gcd(l,x);
                if(p==l*g)
                {
                    d=Math.max(d,j-i+1);
                }
            }
        }
        return d;
    }
}