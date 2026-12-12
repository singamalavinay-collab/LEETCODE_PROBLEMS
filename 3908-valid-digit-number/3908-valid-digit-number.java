class Solution {
    public boolean validDigit(int n, int x) {
        int y=n;
        while(y>=10)
        {
             y=y/10;


        }
        while(n!=0)
        {
            int d=n%10;
            if(d==x&&d!=y)
            {
                return true;
            }
            n=n/10;
        }
        return false;
        
    }
}