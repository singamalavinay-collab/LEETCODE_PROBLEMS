class Solution {
    public boolean canAliceWin(int n) {
        int x=10;
        int c=0;
        while(n>=x)
        {
            n=n-x;
            x--;
            c++;
            
        }
        if(c%2==1)
        {
            return true;
        }
        return false;
        
    }
}