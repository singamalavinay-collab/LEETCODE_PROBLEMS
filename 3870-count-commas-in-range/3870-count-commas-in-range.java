class Solution {
    public int countCommas(int n) {
        if(n>=1&&n<=999)
        {
            return 0;
        }
        int c=0;
        int x=1000;
        while(x<=n)
        {
            c=c+(n-x+1);
            x=x*1000;
        }
        return c;
        
    }
}