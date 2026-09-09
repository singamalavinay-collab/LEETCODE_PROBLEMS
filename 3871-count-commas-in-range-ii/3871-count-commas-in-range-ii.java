class Solution {
    public long countCommas(long n) {
        if(n>=1&&n<=999)
        {
            return 0;
        }
        long c=0;
        long x=1000;
        while(x<=n)
        {
            c=c+(n-x+1);
            x=x*1000;
        }
        return c;
        
    }
}